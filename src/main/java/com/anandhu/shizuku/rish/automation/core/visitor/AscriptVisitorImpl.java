package com.anandhu.shizuku.rish.automation.core.visitor;
import com.anandhu.AscriptBaseVisitor;
import com.anandhu.AscriptParser;
import com.anandhu.shizuku.rish.automation.HierarchyBean;
import com.anandhu.shizuku.rish.automation.core.AutomationProperties;
import com.anandhu.shizuku.rish.automation.scripts.*;
import com.anandhu.shizuku.rish.automation.util.DumpUtils;
import com.anandhu.shizuku.rish.automation.util.StringUtil;


public class AscriptVisitorImpl extends AscriptBaseVisitor<Void> {


    @Override
    public Void visitIfFoundPathStmt(AscriptParser.IfFoundPathStmtContext ctx) {
        return super.visitIfFoundPathStmt(ctx);
    }

    @Override
    public Void visitIfFoundTextStmt(AscriptParser.IfFoundTextStmtContext ctx) {
        String condRaw = ctx.STRING().getText();
        HierarchyBean hierarchyBean = null;
        while(true){
         boolean found =  (boolean)new ClickByTextScript().execute(condRaw);
            if(found){
                break;
            }
            hierarchyBean = DumpUtils.getDump();
            visit(ctx.swipeStmt());
            HierarchyBean hierarchyBean2 = new DumpUiScript().execute();
            if(hierarchyBean.equals(hierarchyBean2)){
                //Swipe Over
                System.out.println("Swipe Over");
                break;
            }
        }
        return null;
    }

    @Override
    public Void visitSwipeStmt(AscriptParser.SwipeStmtContext ctx) {
        new SwipeScript().execute(ctx.INT(0).getText(),
                ctx.INT(1).getText()
                ,ctx.INT(2).getText()
                ,ctx.INT(3).getText()
                ,ctx.INT(4).getText());
        return super.visitSwipeStmt(ctx);
    }

    @Override
    public Void visitOpenActivityStmt(AscriptParser.OpenActivityStmtContext ctx) {
        new OpenActivityScript().execute(StringUtil.removeQuotes(ctx.STRING(0).getText()),StringUtil.removeQuotes(ctx.STRING(1).getText()));
        return super.visitOpenActivityStmt(ctx);
    }

    @Override
    public Void visitClickByPathStmt(AscriptParser.ClickByPathStmtContext ctx) {

        return super.visitClickByPathStmt(ctx);
    }

    @Override
    public Void visitClickByTextStmt(AscriptParser.ClickByTextStmtContext ctx) {
        new ClickByTextScript().execute(ctx.STRING().getText());
        return super.visitClickByTextStmt(ctx);
    }

    @Override
    public Void visitClickStmt(AscriptParser.ClickStmtContext ctx) {
        new ClickScript().execute(ctx.INT(0).getText(),ctx.INT(1).getText());
        return super.visitClickStmt(ctx);
    }

    @Override
    public Void visitDumpUiStmt(AscriptParser.DumpUiStmtContext ctx) {
        new DumpUiScript().execute((Object) null);
        return super.visitDumpUiStmt(ctx);
    }

    @Override
    public Void visitWaitStmt(AscriptParser.WaitStmtContext ctx) {

        int wait =  (ctx.INT() != null) ? Integer.parseInt(ctx.INT().getText()): Integer.parseInt(AutomationProperties.getProperty("default.wait"));
        try {
            Thread.sleep(wait);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return super.visitWaitStmt(ctx);
    }

    @Override
    public Void visitInputKeyeventStmt(AscriptParser.InputKeyeventStmtContext ctx) {
        String raw = ctx.STRING().getText();
        String event = raw.substring(1, raw.length() - 1);
        new InputKeyEventScript().execute(event);

        return super.visitInputKeyeventStmt(ctx);
    }

    @Override
    public Void visitInputTextStmt(AscriptParser.InputTextStmtContext ctx) {
        String raw = ctx.STRING().getText();
        String value = raw.substring(1, raw.length() - 1);
        new InputScript().execute(value);
        return null;
    }
}
