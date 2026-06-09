package com.anandhu.shizuku.rish.automation.core.visitor;
import com.anandhu.AscriptBaseVisitor;
import com.anandhu.AscriptParser;
import com.anandhu.shizuku.rish.automation.HierarchyBean;
import com.anandhu.shizuku.rish.automation.UiNode;
import com.anandhu.shizuku.rish.automation.core.AutomationProperties;
import com.anandhu.shizuku.rish.automation.core.ExecutionContext;
import com.anandhu.shizuku.rish.automation.scripts.*;
import com.anandhu.shizuku.rish.automation.util.DumpUtils;
import com.anandhu.shizuku.rish.automation.util.StringUtil;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class AscriptVisitorImpl extends AscriptBaseVisitor<ExecutionContext> {

    private boolean stopOnFail = false;
    private final Map<String, String> variables = new HashMap<>();

    // ---------------------------
    // Variable Resolution Helpers
    // ---------------------------

    /**
     * Resolves a value context to its string representation.
     * Handles STRING (with quote removal and variable interpolation),
     * INT (as-is), and VARREF (variable lookup).
     */
    private String resolveValue(AscriptParser.ValueContext ctx) {
        if (ctx.STRING() != null) {
            String raw = StringUtil.removeQuotes(ctx.STRING().getText());
            return interpolateVariables(raw);
        } else if (ctx.INT() != null) {
            return ctx.INT().getText();
        } else if (ctx.VARREF() != null) {
            String varName = ctx.VARREF().getText();
            if (!variables.containsKey(varName)) {
                System.out.println("[WARNING] Undefined variable: " + varName);
                return "";
            }
            return variables.get(varName);
        }
        return "";
    }

    /**
     * Resolves a value context to an integer.
     * Returns 0 if parsing fails.
     */
    private int resolveIntValue(AscriptParser.ValueContext ctx) {
        String val = resolveValue(ctx);
        try {
            return Integer.parseInt(val);
        } catch (NumberFormatException e) {
            System.out.println("[WARNING] Cannot convert to int: " + val);
            return 0;
        }
    }

    /**
     * Interpolates $variable references within a string.
     * E.g., "Hello $name" becomes "Hello John" if $name = "John".
     */
    private String interpolateVariables(String input) {
        if (input == null || !input.contains("$")) return input;
        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i < input.length()) {
            if (input.charAt(i) == '$') {
                // Extract variable name
                int start = i;
                i++; // skip $
                while (i < input.length() && (Character.isLetterOrDigit(input.charAt(i)) || input.charAt(i) == '_')) {
                    i++;
                }
                String varName = input.substring(start, i);
                if (variables.containsKey(varName)) {
                    result.append(variables.get(varName));
                } else {
                    result.append(varName); // leave as-is if undefined
                }
            } else {
                result.append(input.charAt(i));
                i++;
            }
        }
        return result.toString();
    }

    // ---------------------------
    // UI Search Helpers
    // ---------------------------

    private boolean hasText(UiNode node, String text) {
        if (node == null) return false;
        if (text.equalsIgnoreCase(node.getText())) return true;
        if (node.getChildren() != null) {
            for (UiNode child : node.getChildren()) {
                if (hasText(child, text)) return true;
            }
        }
        return false;
    }

    private boolean hasResourceId(UiNode node, String resourceId) {
        if (node == null) return false;
        if (resourceId.equals(node.getResourceId())) return true;
        if (node.getChildren() != null) {
            for (UiNode child : node.getChildren()) {
                if (hasResourceId(child, resourceId)) return true;
            }
        }
        return false;
    }

    private boolean hasContentDesc(UiNode node, String contentDesc) {
        if (node == null) return false;
        if (contentDesc.equals(node.getContentDesc())) return true;
        if (node.getChildren() != null) {
            for (UiNode child : node.getChildren()) {
                if (hasContentDesc(child, contentDesc)) return true;
            }
        }
        return false;
    }

    // ---------------------------
    // Script & Header
    // ---------------------------

    @Override
    public ExecutionContext visitScript(AscriptParser.ScriptContext ctx) {
        if (ctx.header() != null) {
            visit(ctx.header());
        }
        for (AscriptParser.StatementContext stmt : ctx.statement()) {
            ExecutionContext result = visit(stmt);
            if (stopOnFail && result == ExecutionContext.FAIL) {
                throw new RuntimeException("STOP_ON_FAIL: Statement failed, aborting script.");
            }
        }
        return ExecutionContext.SUCCESS;
    }

    @Override
    public ExecutionContext visitHeader(AscriptParser.HeaderContext ctx) {
        stopOnFail = "TRUE".equals(ctx.BOOLEAN().getText());
        return ExecutionContext.SUCCESS;
    }

    // ---------------------------
    // Variables
    // ---------------------------

    @Override
    public ExecutionContext visitSetVarStmt(AscriptParser.SetVarStmtContext ctx) {
        String varName = ctx.VARREF().getText();
        String val = resolveValue(ctx.value());
        variables.put(varName, val);
        System.out.println("[SET] " + varName + " = " + val);
        return ExecutionContext.SUCCESS;
    }

    // ---------------------------
    // IF / ELSE Conditional
    // ---------------------------

    @Override
    public ExecutionContext visitIfStmt(AscriptParser.IfStmtContext ctx) {
        ExecutionContext condResult = visit(ctx.condition());
        boolean conditionTrue = (condResult == ExecutionContext.SUCCESS);
        System.out.println("[IF] condition = " + conditionTrue);

        if (conditionTrue) {
            // Execute the IF block
            for (AscriptParser.StatementContext stmt : ctx.block(0).statement()) {
                ExecutionContext result = visit(stmt);
                if (stopOnFail && result == ExecutionContext.FAIL) {
                    return ExecutionContext.FAIL;
                }
            }
        } else if (ctx.block().size() > 1) {
            // Execute the ELSE block
            System.out.println("[ELSE]");
            for (AscriptParser.StatementContext stmt : ctx.block(1).statement()) {
                ExecutionContext result = visit(stmt);
                if (stopOnFail && result == ExecutionContext.FAIL) {
                    return ExecutionContext.FAIL;
                }
            }
        }
        return ExecutionContext.SUCCESS;
    }

    // ---------------------------
    // WHILE Loop
    // ---------------------------

    @Override
    public ExecutionContext visitWhileStmt(AscriptParser.WhileStmtContext ctx) {
        int maxIterations = Integer.parseInt(
            AutomationProperties.getProperty("while.max.iterations", "1000"));
        int iteration = 0;

        System.out.println("[WHILE] entering loop");
        while (true) {
            ExecutionContext condResult = visit(ctx.condition());
            if (condResult != ExecutionContext.SUCCESS) {
                System.out.println("[WHILE] condition false, exiting after " + iteration + " iterations");
                break;
            }
            iteration++;
            if (iteration > maxIterations) {
                System.out.println("[WHILE] max iterations reached (" + maxIterations + "), aborting");
                return ExecutionContext.FAIL;
            }
            System.out.println("[WHILE] iteration " + iteration);
            for (AscriptParser.StatementContext stmt : ctx.block().statement()) {
                ExecutionContext result = visit(stmt);
                if (stopOnFail && result == ExecutionContext.FAIL) {
                    System.out.println("[WHILE] stopped at iteration " + iteration + " due to failure");
                    return ExecutionContext.FAIL;
                }
            }
        }
        return ExecutionContext.SUCCESS;
    }

    // ---------------------------
    // Condition Visitors
    // ---------------------------

    @Override
    public ExecutionContext visitFoundTextCond(AscriptParser.FoundTextCondContext ctx) {
        String text = resolveValue(ctx.value());
        System.out.println("[CONDITION] FOUND_TEXT " + text);
        HierarchyBean hierarchy = new DumpUiScript().execute();
        if (hierarchy == null || hierarchy.getNode() == null) {
            return ExecutionContext.FAIL;
        }
        return ExecutionContext.status(hasText(hierarchy.getNode(), text));
    }

    @Override
    public ExecutionContext visitFoundResIdCond(AscriptParser.FoundResIdCondContext ctx) {
        String resourceId = resolveValue(ctx.value());
        System.out.println("[CONDITION] FOUND_RESOURCE_ID " + resourceId);
        HierarchyBean hierarchy = new DumpUiScript().execute();
        if (hierarchy == null || hierarchy.getNode() == null) {
            return ExecutionContext.FAIL;
        }
        return ExecutionContext.status(hasResourceId(hierarchy.getNode(), resourceId));
    }

    @Override
    public ExecutionContext visitFoundContentDescCond(AscriptParser.FoundContentDescCondContext ctx) {
        String contentDesc = resolveValue(ctx.value());
        System.out.println("[CONDITION] FOUND_CONTENT_DESC " + contentDesc);
        HierarchyBean hierarchy = new DumpUiScript().execute();
        if (hierarchy == null || hierarchy.getNode() == null) {
            return ExecutionContext.FAIL;
        }
        return ExecutionContext.status(hasContentDesc(hierarchy.getNode(), contentDesc));
    }

    @Override
    public ExecutionContext visitNotCond(AscriptParser.NotCondContext ctx) {
        ExecutionContext inner = visit(ctx.condition());
        return (inner == ExecutionContext.SUCCESS) ? ExecutionContext.FAIL : ExecutionContext.SUCCESS;
    }

    @Override
    public ExecutionContext visitEqualsCond(AscriptParser.EqualsCondContext ctx) {
        String left = resolveValue(ctx.value(0));
        String right = resolveValue(ctx.value(1));
        System.out.println("[CONDITION] " + left + " == " + right);
        return ExecutionContext.status(left.equals(right));
    }

    @Override
    public ExecutionContext visitNotEqualsCond(AscriptParser.NotEqualsCondContext ctx) {
        String left = resolveValue(ctx.value(0));
        String right = resolveValue(ctx.value(1));
        System.out.println("[CONDITION] " + left + " != " + right);
        return ExecutionContext.status(!left.equals(right));
    }

    @Override
    public ExecutionContext visitLessThanCond(AscriptParser.LessThanCondContext ctx) {
        int left = resolveIntValue(ctx.value(0));
        int right = resolveIntValue(ctx.value(1));
        System.out.println("[CONDITION] " + left + " < " + right);
        return ExecutionContext.status(left < right);
    }

    @Override
    public ExecutionContext visitGreaterThanCond(AscriptParser.GreaterThanCondContext ctx) {
        int left = resolveIntValue(ctx.value(0));
        int right = resolveIntValue(ctx.value(1));
        System.out.println("[CONDITION] " + left + " > " + right);
        return ExecutionContext.status(left > right);
    }

    @Override
    public ExecutionContext visitLessEqualCond(AscriptParser.LessEqualCondContext ctx) {
        int left = resolveIntValue(ctx.value(0));
        int right = resolveIntValue(ctx.value(1));
        System.out.println("[CONDITION] " + left + " <= " + right);
        return ExecutionContext.status(left <= right);
    }

    @Override
    public ExecutionContext visitGreaterEqualCond(AscriptParser.GreaterEqualCondContext ctx) {
        int left = resolveIntValue(ctx.value(0));
        int right = resolveIntValue(ctx.value(1));
        System.out.println("[CONDITION] " + left + " >= " + right);
        return ExecutionContext.status(left >= right);
    }

    // ---------------------------
    // Input Simulation
    // ---------------------------

    @Override
    public ExecutionContext visitWaitStmt(AscriptParser.WaitStmtContext ctx) {
        int wait;
        if (ctx.value() != null) {
            wait = resolveIntValue(ctx.value());
        } else {
            wait = Integer.parseInt(AutomationProperties.getProperty("default.wait", "3000"));
        }
        System.out.println("[WAIT] " + wait + "ms");
        try {
            Thread.sleep(wait);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
        return ExecutionContext.SUCCESS;
    }

    @Override
    public ExecutionContext visitClickStmt(AscriptParser.ClickStmtContext ctx) {
        String x = ctx.INT(0).getText();
        String y = ctx.INT(1).getText();
        System.out.println("[CLICK] (" + x + ", " + y + ")");
        new ClickScript().execute(x, y);
        return ExecutionContext.SUCCESS;
    }

    @Override
    public ExecutionContext visitLongPressStmt(AscriptParser.LongPressStmtContext ctx) {
        String x = ctx.INT(0).getText();
        String y = ctx.INT(1).getText();
        System.out.println("[LONG_PRESS] (" + x + ", " + y + ")");
        if (ctx.INT().size() > 2) {
            new LongPressScript().execute(x, y, ctx.INT(2).getText());
        } else {
            new LongPressScript().execute(x, y);
        }
        return ExecutionContext.SUCCESS;
    }

    @Override
    public ExecutionContext visitDoubleTapStmt(AscriptParser.DoubleTapStmtContext ctx) {
        String x = ctx.INT(0).getText();
        String y = ctx.INT(1).getText();
        System.out.println("[DOUBLE_TAP] (" + x + ", " + y + ")");
        new DoubleTapScript().execute(x, y);
        try { Thread.sleep(50); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        new DoubleTapScript().execute(x, y);
        return ExecutionContext.SUCCESS;
    }

    @Override
    public ExecutionContext visitSwipeStmt(AscriptParser.SwipeStmtContext ctx) {
        String x1 = ctx.INT(0).getText();
        String y1 = ctx.INT(1).getText();
        String x2 = ctx.INT(2).getText();
        String y2 = ctx.INT(3).getText();
        String dur = ctx.INT(4).getText();
        System.out.println("[SWIPE] (" + x1 + "," + y1 + ") -> (" + x2 + "," + y2 + ") dur=" + dur);
        new SwipeScript().execute(x1, y1, x2, y2, dur);
        return ExecutionContext.SUCCESS;
    }

    @Override
    public ExecutionContext visitPinchStmt(AscriptParser.PinchStmtContext ctx) {
        String cx = ctx.INT(0).getText();
        String cy = ctx.INT(1).getText();
        String direction = StringUtil.removeQuotes(ctx.STRING().getText());
        System.out.println("[PINCH] center=(" + cx + "," + cy + ") direction=" + direction);
        if (ctx.INT().size() > 2) {
            new PinchScript().execute(cx, cy, direction, ctx.INT(2).getText());
        } else {
            new PinchScript().execute(cx, cy, direction);
        }
        return ExecutionContext.SUCCESS;
    }

    @Override
    public ExecutionContext visitInputTextStmt(AscriptParser.InputTextStmtContext ctx) {
        String value = resolveValue(ctx.value());
        System.out.println("[INPUT] " + value);
        new InputScript().execute(value);
        return ExecutionContext.SUCCESS;
    }

    @Override
    public ExecutionContext visitInputKeyeventStmt(AscriptParser.InputKeyeventStmtContext ctx) {
        String event = StringUtil.removeQuotes(ctx.STRING().getText());
        System.out.println("[INPUT KEYEVENT] " + event);
        new InputKeyEventScript().execute(event);
        return ExecutionContext.SUCCESS;
    }

    // ---------------------------
    // UI Inspection & Click by Attribute
    // ---------------------------

    @Override
    public ExecutionContext visitDumpUiStmt(AscriptParser.DumpUiStmtContext ctx) {
        System.out.println("[DUMP_UI]");
        new DumpUiScript().execute((Object) null);
        return ExecutionContext.SUCCESS;
    }

    @Override
    public ExecutionContext visitClickByTextStmt(AscriptParser.ClickByTextStmtContext ctx) {
        String text = resolveValue(ctx.value());
        // Re-add quotes for the script executor which expects quoted strings
        String quoted = "\"" + text + "\"";
        System.out.println("[CLICK_BY_TEXT] " + text);
        boolean result = (boolean) new ClickByTextScript().execute(quoted);
        return ExecutionContext.status(result);
    }

    @Override
    public ExecutionContext visitClickByPathStmt(AscriptParser.ClickByPathStmtContext ctx) {
        System.out.println("[CLICK_BY_PATH] (stub)");
        return ExecutionContext.FAIL;
    }

    @Override
    public ExecutionContext visitClickByResourceIdStmt(AscriptParser.ClickByResourceIdStmtContext ctx) {
        String resourceId = resolveValue(ctx.value());
        String quoted = "\"" + resourceId + "\"";
        System.out.println("[CLICK_BY_RESOURCE_ID] " + resourceId);
        boolean result = (boolean) new ClickByResourceIdScript().execute(quoted);
        return ExecutionContext.status(result);
    }

    @Override
    public ExecutionContext visitClickByContentDescStmt(AscriptParser.ClickByContentDescStmtContext ctx) {
        String contentDesc = resolveValue(ctx.value());
        String quoted = "\"" + contentDesc + "\"";
        System.out.println("[CLICK_BY_CONTENT_DESC] " + contentDesc);
        boolean result = (boolean) new ClickByContentDescScript().execute(quoted);
        return ExecutionContext.status(result);
    }

    @Override
    public ExecutionContext visitClickFromGroupStmt(AscriptParser.ClickFromGroupStmtContext ctx) {
        String resId = StringUtil.removeQuotes(ctx.STRING(0).getText());
        String groupText = StringUtil.removeQuotes(ctx.STRING(1).getText());
        String clickText = StringUtil.removeQuotes(ctx.STRING(2).getText());
        System.out.println("[CLICK_FROM_GROUP] resId=" + resId + " group=" + groupText + " click=" + clickText);
        boolean result = (boolean) new ClickFromGroupScript().execute(resId, groupText, clickText);
        return ExecutionContext.status(result);
    }

    // ---------------------------
    // Activity & App Management
    // ---------------------------

    @Override
    public ExecutionContext visitOpenActivityStmt(AscriptParser.OpenActivityStmtContext ctx) {
        String pkg = resolveValue(ctx.value(0));
        String activity = resolveValue(ctx.value(1));
        System.out.println("[OPEN_ACTIVITY] " + pkg + "/" + activity);
        new OpenActivityScript().execute(pkg, activity);
        return ExecutionContext.SUCCESS;
    }

    @Override
    public ExecutionContext visitForceStopStmt(AscriptParser.ForceStopStmtContext ctx) {
        String pkg = resolveValue(ctx.value());
        System.out.println("[FORCE_STOP] " + pkg);
        new ForceStopScript().execute(pkg);
        return ExecutionContext.SUCCESS;
    }

    @Override
    public ExecutionContext visitClearDataStmt(AscriptParser.ClearDataStmtContext ctx) {
        String pkg = StringUtil.removeQuotes(ctx.STRING().getText());
        System.out.println("[CLEAR_DATA] " + pkg);
        new ClearDataScript().execute(pkg);
        return ExecutionContext.SUCCESS;
    }

    @Override
    public ExecutionContext visitInstallApkStmt(AscriptParser.InstallApkStmtContext ctx) {
        String path = StringUtil.removeQuotes(ctx.STRING().getText());
        System.out.println("[INSTALL_APK] " + path);
        new InstallApkScript().execute(path);
        return ExecutionContext.SUCCESS;
    }

    @Override
    public ExecutionContext visitUninstallStmt(AscriptParser.UninstallStmtContext ctx) {
        String pkg = StringUtil.removeQuotes(ctx.STRING().getText());
        System.out.println("[UNINSTALL] " + pkg);
        new UninstallScript().execute(pkg);
        return ExecutionContext.SUCCESS;
    }

    // ---------------------------
    // Service & Broadcast
    // ---------------------------

    @Override
    public ExecutionContext visitBroadcastStmt(AscriptParser.BroadcastStmtContext ctx) {
        List<org.antlr.v4.runtime.tree.TerminalNode> strings = ctx.STRING();
        String action = StringUtil.removeQuotes(strings.get(0).getText());
        System.out.println("[BROADCAST] action=" + action);
        Object[] args = new Object[strings.size()];
        for (int i = 0; i < strings.size(); i++) {
            args[i] = StringUtil.removeQuotes(strings.get(i).getText());
        }
        new BroadcastScript().execute(args);
        return ExecutionContext.SUCCESS;
    }

    @Override
    public ExecutionContext visitStartServiceStmt(AscriptParser.StartServiceStmtContext ctx) {
        String pkg = StringUtil.removeQuotes(ctx.STRING(0).getText());
        String service = StringUtil.removeQuotes(ctx.STRING(1).getText());
        System.out.println("[START_SERVICE] " + pkg + "/" + service);
        new StartServiceScript().execute(pkg, service);
        return ExecutionContext.SUCCESS;
    }

    @Override
    public ExecutionContext visitStopServiceStmt(AscriptParser.StopServiceStmtContext ctx) {
        String pkg = StringUtil.removeQuotes(ctx.STRING(0).getText());
        String service = StringUtil.removeQuotes(ctx.STRING(1).getText());
        System.out.println("[STOP_SERVICE] " + pkg + "/" + service);
        new StopServiceScript().execute(pkg, service);
        return ExecutionContext.SUCCESS;
    }

    // ---------------------------
    // Permissions
    // ---------------------------

    @Override
    public ExecutionContext visitGrantPermissionStmt(AscriptParser.GrantPermissionStmtContext ctx) {
        String pkg = StringUtil.removeQuotes(ctx.STRING(0).getText());
        String perm = StringUtil.removeQuotes(ctx.STRING(1).getText());
        System.out.println("[GRANT_PERMISSION] " + pkg + " " + perm);
        new GrantPermissionScript().execute(pkg, perm);
        return ExecutionContext.SUCCESS;
    }

    @Override
    public ExecutionContext visitRevokePermissionStmt(AscriptParser.RevokePermissionStmtContext ctx) {
        String pkg = StringUtil.removeQuotes(ctx.STRING(0).getText());
        String perm = StringUtil.removeQuotes(ctx.STRING(1).getText());
        System.out.println("[REVOKE_PERMISSION] " + pkg + " " + perm);
        new RevokePermissionScript().execute(pkg, perm);
        return ExecutionContext.SUCCESS;
    }

    // ---------------------------
    // Package Management
    // ---------------------------

    @Override
    public ExecutionContext visitListPackagesStmt(AscriptParser.ListPackagesStmtContext ctx) {
        System.out.println("[LIST_PACKAGES]");
        if (ctx.STRING() != null) {
            new ListPackagesScript().execute(StringUtil.removeQuotes(ctx.STRING().getText()));
        } else {
            new ListPackagesScript().execute((Object) null);
        }
        return ExecutionContext.SUCCESS;
    }

    // ---------------------------
    // Screen Capture
    // ---------------------------

    @Override
    public ExecutionContext visitScreenshotStmt(AscriptParser.ScreenshotStmtContext ctx) {
        System.out.println("[SCREENSHOT]");
        if (ctx.STRING() != null) {
            new ScreenshotScript().execute(StringUtil.removeQuotes(ctx.STRING().getText()));
        } else {
            new ScreenshotScript().execute();
        }
        return ExecutionContext.SUCCESS;
    }

    @Override
    public ExecutionContext visitScreenRecordStmt(AscriptParser.ScreenRecordStmtContext ctx) {
        System.out.println("[SCREEN_RECORD]");
        if (ctx.STRING() != null && ctx.INT() != null) {
            new ScreenRecordScript().execute(StringUtil.removeQuotes(ctx.STRING().getText()), ctx.INT().getText());
        } else if (ctx.STRING() != null) {
            new ScreenRecordScript().execute(StringUtil.removeQuotes(ctx.STRING().getText()));
        } else {
            new ScreenRecordScript().execute();
        }
        return ExecutionContext.SUCCESS;
    }

    // ---------------------------
    // System Properties & Settings
    // ---------------------------

    @Override
    public ExecutionContext visitSetPropStmt(AscriptParser.SetPropStmtContext ctx) {
        String key = StringUtil.removeQuotes(ctx.STRING(0).getText());
        String value = StringUtil.removeQuotes(ctx.STRING(1).getText());
        System.out.println("[SET_PROP] " + key + "=" + value);
        new SetPropScript().execute(key, value);
        return ExecutionContext.SUCCESS;
    }

    @Override
    public ExecutionContext visitGetPropStmt(AscriptParser.GetPropStmtContext ctx) {
        String key = StringUtil.removeQuotes(ctx.STRING().getText());
        System.out.println("[GET_PROP] " + key);
        new GetPropScript().execute(key);
        return ExecutionContext.SUCCESS;
    }

    @Override
    public ExecutionContext visitSettingsPutStmt(AscriptParser.SettingsPutStmtContext ctx) {
        String ns = StringUtil.removeQuotes(ctx.STRING(0).getText());
        String key = StringUtil.removeQuotes(ctx.STRING(1).getText());
        String val = StringUtil.removeQuotes(ctx.STRING(2).getText());
        System.out.println("[SETTINGS_PUT] " + ns + " " + key + "=" + val);
        new SettingsPutScript().execute(ns, key, val);
        return ExecutionContext.SUCCESS;
    }

    @Override
    public ExecutionContext visitSettingsGetStmt(AscriptParser.SettingsGetStmtContext ctx) {
        String ns = StringUtil.removeQuotes(ctx.STRING(0).getText());
        String key = StringUtil.removeQuotes(ctx.STRING(1).getText());
        System.out.println("[SETTINGS_GET] " + ns + " " + key);
        new SettingsGetScript().execute(ns, key);
        return ExecutionContext.SUCCESS;
    }

    // ---------------------------
    // Display Management
    // ---------------------------

    @Override
    public ExecutionContext visitWmSizeStmt(AscriptParser.WmSizeStmtContext ctx) {
        String size = StringUtil.removeQuotes(ctx.STRING().getText());
        System.out.println("[WM_SIZE] " + size);
        new WmSizeScript().execute(size);
        return ExecutionContext.SUCCESS;
    }

    @Override
    public ExecutionContext visitWmDensityStmt(AscriptParser.WmDensityStmtContext ctx) {
        String density = StringUtil.removeQuotes(ctx.STRING().getText());
        System.out.println("[WM_DENSITY] " + density);
        new WmDensityScript().execute(density);
        return ExecutionContext.SUCCESS;
    }

    // ---------------------------
    // System Info
    // ---------------------------

    @Override
    public ExecutionContext visitDumpsysStmt(AscriptParser.DumpsysStmtContext ctx) {
        String service = StringUtil.removeQuotes(ctx.STRING().getText());
        System.out.println("[DUMPSYS] " + service);
        new DumpsysScript().execute(service);
        return ExecutionContext.SUCCESS;
    }

    // ---------------------------
    // Raw Shell
    // ---------------------------

    @Override
    public ExecutionContext visitShellStmt(AscriptParser.ShellStmtContext ctx) {
        String command = resolveValue(ctx.value());
        System.out.println("[SHELL] " + command);
        // Split the command string by spaces for the shell executor
        String[] parts = command.split("\\s+");
        new ShellScript().execute((Object[]) parts);
        return ExecutionContext.SUCCESS;
    }

    // ---------------------------
    // Control Flow
    // ---------------------------

    @Override
    public ExecutionContext visitRepeatStmt(AscriptParser.RepeatStmtContext ctx) {
        int count = Integer.parseInt(ctx.INT().getText());
        System.out.println("[REPEAT] " + count + " times");
        for (int i = 0; i < count; i++) {
            System.out.println("[REPEAT] iteration " + (i + 1) + "/" + count);
            for (AscriptParser.StatementContext stmt : ctx.statement()) {
                ExecutionContext result = visit(stmt);
                if (stopOnFail && result == ExecutionContext.FAIL) {
                    System.out.println("[REPEAT] stopped at iteration " + (i + 1) + " due to failure");
                    return ExecutionContext.FAIL;
                }
            }
        }
        return ExecutionContext.SUCCESS;
    }

    // ---------------------------
    // Logging & Assertions
    // ---------------------------

    @Override
    public ExecutionContext visitLogStmt(AscriptParser.LogStmtContext ctx) {
        String msg = resolveValue(ctx.value());
        System.out.println("[LOG] " + msg);
        return ExecutionContext.SUCCESS;
    }

    @Override
    public ExecutionContext visitAssertFoundTextStmt(AscriptParser.AssertFoundTextStmtContext ctx) {
        String text = resolveValue(ctx.value());
        System.out.println("[ASSERT_FOUND_TEXT] " + text);
        HierarchyBean hierarchy = new DumpUiScript().execute();
        if (hierarchy == null || hierarchy.getNode() == null) {
            System.out.println("[ASSERT_FOUND_TEXT] FAIL - No UI dump");
            return ExecutionContext.FAIL;
        }
        boolean found = hasText(hierarchy.getNode(), text);
        if (!found) {
            System.out.println("[ASSERT_FOUND_TEXT] FAIL - Text not found: " + text);
            return ExecutionContext.FAIL;
        }
        System.out.println("[ASSERT_FOUND_TEXT] PASS");
        return ExecutionContext.SUCCESS;
    }

    // ---------------------------
    // IFFOUND Structures (scroll-search)
    // ---------------------------

    @Override
    public ExecutionContext visitIfFoundTextStmt(AscriptParser.IfFoundTextStmtContext ctx) {
        String text = ctx.STRING().getText();
        System.out.println("[IFFOUND CLICK_BY_TEXT] " + text);
        return executeIfFound(
            () -> (boolean) new ClickByTextScript().execute(text),
            ctx.swipeStmt()
        );
    }

    @Override
    public ExecutionContext visitIfFoundPathStmt(AscriptParser.IfFoundPathStmtContext ctx) {
        System.out.println("[IFFOUND CLICK_BY_PATH] (stub)");
        return ExecutionContext.FAIL;
    }

    @Override
    public ExecutionContext visitIfFoundResourceIdStmt(AscriptParser.IfFoundResourceIdStmtContext ctx) {
        String resourceId = ctx.STRING().getText();
        System.out.println("[IFFOUND CLICK_BY_RESOURCE_ID] " + resourceId);
        return executeIfFound(
            () -> (boolean) new ClickByResourceIdScript().execute(resourceId),
            ctx.swipeStmt()
        );
    }

    @Override
    public ExecutionContext visitIfFoundContentDescStmt(AscriptParser.IfFoundContentDescStmtContext ctx) {
        String contentDesc = ctx.STRING().getText();
        System.out.println("[IFFOUND CLICK_BY_CONTENT_DESC] " + contentDesc);
        return executeIfFound(
            () -> (boolean) new ClickByContentDescScript().execute(contentDesc),
            ctx.swipeStmt()
        );
    }

    @Override
    public ExecutionContext visitIfFoundClickFromGroupStmt(AscriptParser.IfFoundClickFromGroupStmtContext ctx) {
        String resId = StringUtil.removeQuotes(ctx.STRING(0).getText());
        String groupText = StringUtil.removeQuotes(ctx.STRING(1).getText());
        String clickText = StringUtil.removeQuotes(ctx.STRING(2).getText());
        System.out.println("[IFFOUND CLICK_FROM_GROUP] resId=" + resId + " group=" + groupText + " click=" + clickText);
        return executeIfFound(
            () -> (boolean) new ClickFromGroupScript().execute(resId, groupText, clickText),
            ctx.swipeStmt()
        );
    }

    // ---------------------------
    // Helper: IFFOUND scroll-search loop
    // ---------------------------

    @FunctionalInterface
    private interface ClickAttempt {
        boolean tryClick();
    }

    private ExecutionContext executeIfFound(ClickAttempt clickAttempt, AscriptParser.SwipeStmtContext swipeCtx) {
        while (true) {
            boolean found = clickAttempt.tryClick();
            if (found) {
                return ExecutionContext.SUCCESS;
            }
            // Get current UI state before swipe
            HierarchyBean before = DumpUtils.getDump();
            // Perform the swipe
            visit(swipeCtx);
            // Get UI state after swipe
            HierarchyBean after = new DumpUiScript().execute();
            // If UI didn't change, we've reached the end of scrollable area
            if (before != null && before.equals(after)) {
                System.out.println("[IFFOUND] Swipe did not change UI — end of scroll reached");
                return ExecutionContext.FAIL;
            }
        }
    }
}
