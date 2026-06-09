// Generated from com/anandhu/Ascript.g4 by ANTLR 4.13.1
package com.anandhu;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link AscriptParser}.
 */
public interface AscriptListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link AscriptParser#script}.
	 * @param ctx the parse tree
	 */
	void enterScript(AscriptParser.ScriptContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#script}.
	 * @param ctx the parse tree
	 */
	void exitScript(AscriptParser.ScriptContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#header}.
	 * @param ctx the parse tree
	 */
	void enterHeader(AscriptParser.HeaderContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#header}.
	 * @param ctx the parse tree
	 */
	void exitHeader(AscriptParser.HeaderContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(AscriptParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(AscriptParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#value}.
	 * @param ctx the parse tree
	 */
	void enterValue(AscriptParser.ValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#value}.
	 * @param ctx the parse tree
	 */
	void exitValue(AscriptParser.ValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock(AscriptParser.BlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock(AscriptParser.BlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#setVarStmt}.
	 * @param ctx the parse tree
	 */
	void enterSetVarStmt(AscriptParser.SetVarStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#setVarStmt}.
	 * @param ctx the parse tree
	 */
	void exitSetVarStmt(AscriptParser.SetVarStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#ifStmt}.
	 * @param ctx the parse tree
	 */
	void enterIfStmt(AscriptParser.IfStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#ifStmt}.
	 * @param ctx the parse tree
	 */
	void exitIfStmt(AscriptParser.IfStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#whileStmt}.
	 * @param ctx the parse tree
	 */
	void enterWhileStmt(AscriptParser.WhileStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#whileStmt}.
	 * @param ctx the parse tree
	 */
	void exitWhileStmt(AscriptParser.WhileStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code foundTextCond}
	 * labeled alternative in {@link AscriptParser#condition}.
	 * @param ctx the parse tree
	 */
	void enterFoundTextCond(AscriptParser.FoundTextCondContext ctx);
	/**
	 * Exit a parse tree produced by the {@code foundTextCond}
	 * labeled alternative in {@link AscriptParser#condition}.
	 * @param ctx the parse tree
	 */
	void exitFoundTextCond(AscriptParser.FoundTextCondContext ctx);
	/**
	 * Enter a parse tree produced by the {@code foundResIdCond}
	 * labeled alternative in {@link AscriptParser#condition}.
	 * @param ctx the parse tree
	 */
	void enterFoundResIdCond(AscriptParser.FoundResIdCondContext ctx);
	/**
	 * Exit a parse tree produced by the {@code foundResIdCond}
	 * labeled alternative in {@link AscriptParser#condition}.
	 * @param ctx the parse tree
	 */
	void exitFoundResIdCond(AscriptParser.FoundResIdCondContext ctx);
	/**
	 * Enter a parse tree produced by the {@code foundContentDescCond}
	 * labeled alternative in {@link AscriptParser#condition}.
	 * @param ctx the parse tree
	 */
	void enterFoundContentDescCond(AscriptParser.FoundContentDescCondContext ctx);
	/**
	 * Exit a parse tree produced by the {@code foundContentDescCond}
	 * labeled alternative in {@link AscriptParser#condition}.
	 * @param ctx the parse tree
	 */
	void exitFoundContentDescCond(AscriptParser.FoundContentDescCondContext ctx);
	/**
	 * Enter a parse tree produced by the {@code notCond}
	 * labeled alternative in {@link AscriptParser#condition}.
	 * @param ctx the parse tree
	 */
	void enterNotCond(AscriptParser.NotCondContext ctx);
	/**
	 * Exit a parse tree produced by the {@code notCond}
	 * labeled alternative in {@link AscriptParser#condition}.
	 * @param ctx the parse tree
	 */
	void exitNotCond(AscriptParser.NotCondContext ctx);
	/**
	 * Enter a parse tree produced by the {@code equalsCond}
	 * labeled alternative in {@link AscriptParser#condition}.
	 * @param ctx the parse tree
	 */
	void enterEqualsCond(AscriptParser.EqualsCondContext ctx);
	/**
	 * Exit a parse tree produced by the {@code equalsCond}
	 * labeled alternative in {@link AscriptParser#condition}.
	 * @param ctx the parse tree
	 */
	void exitEqualsCond(AscriptParser.EqualsCondContext ctx);
	/**
	 * Enter a parse tree produced by the {@code notEqualsCond}
	 * labeled alternative in {@link AscriptParser#condition}.
	 * @param ctx the parse tree
	 */
	void enterNotEqualsCond(AscriptParser.NotEqualsCondContext ctx);
	/**
	 * Exit a parse tree produced by the {@code notEqualsCond}
	 * labeled alternative in {@link AscriptParser#condition}.
	 * @param ctx the parse tree
	 */
	void exitNotEqualsCond(AscriptParser.NotEqualsCondContext ctx);
	/**
	 * Enter a parse tree produced by the {@code lessThanCond}
	 * labeled alternative in {@link AscriptParser#condition}.
	 * @param ctx the parse tree
	 */
	void enterLessThanCond(AscriptParser.LessThanCondContext ctx);
	/**
	 * Exit a parse tree produced by the {@code lessThanCond}
	 * labeled alternative in {@link AscriptParser#condition}.
	 * @param ctx the parse tree
	 */
	void exitLessThanCond(AscriptParser.LessThanCondContext ctx);
	/**
	 * Enter a parse tree produced by the {@code greaterThanCond}
	 * labeled alternative in {@link AscriptParser#condition}.
	 * @param ctx the parse tree
	 */
	void enterGreaterThanCond(AscriptParser.GreaterThanCondContext ctx);
	/**
	 * Exit a parse tree produced by the {@code greaterThanCond}
	 * labeled alternative in {@link AscriptParser#condition}.
	 * @param ctx the parse tree
	 */
	void exitGreaterThanCond(AscriptParser.GreaterThanCondContext ctx);
	/**
	 * Enter a parse tree produced by the {@code lessEqualCond}
	 * labeled alternative in {@link AscriptParser#condition}.
	 * @param ctx the parse tree
	 */
	void enterLessEqualCond(AscriptParser.LessEqualCondContext ctx);
	/**
	 * Exit a parse tree produced by the {@code lessEqualCond}
	 * labeled alternative in {@link AscriptParser#condition}.
	 * @param ctx the parse tree
	 */
	void exitLessEqualCond(AscriptParser.LessEqualCondContext ctx);
	/**
	 * Enter a parse tree produced by the {@code greaterEqualCond}
	 * labeled alternative in {@link AscriptParser#condition}.
	 * @param ctx the parse tree
	 */
	void enterGreaterEqualCond(AscriptParser.GreaterEqualCondContext ctx);
	/**
	 * Exit a parse tree produced by the {@code greaterEqualCond}
	 * labeled alternative in {@link AscriptParser#condition}.
	 * @param ctx the parse tree
	 */
	void exitGreaterEqualCond(AscriptParser.GreaterEqualCondContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#waitStmt}.
	 * @param ctx the parse tree
	 */
	void enterWaitStmt(AscriptParser.WaitStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#waitStmt}.
	 * @param ctx the parse tree
	 */
	void exitWaitStmt(AscriptParser.WaitStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#clickStmt}.
	 * @param ctx the parse tree
	 */
	void enterClickStmt(AscriptParser.ClickStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#clickStmt}.
	 * @param ctx the parse tree
	 */
	void exitClickStmt(AscriptParser.ClickStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#longPressStmt}.
	 * @param ctx the parse tree
	 */
	void enterLongPressStmt(AscriptParser.LongPressStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#longPressStmt}.
	 * @param ctx the parse tree
	 */
	void exitLongPressStmt(AscriptParser.LongPressStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#doubleTapStmt}.
	 * @param ctx the parse tree
	 */
	void enterDoubleTapStmt(AscriptParser.DoubleTapStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#doubleTapStmt}.
	 * @param ctx the parse tree
	 */
	void exitDoubleTapStmt(AscriptParser.DoubleTapStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#swipeStmt}.
	 * @param ctx the parse tree
	 */
	void enterSwipeStmt(AscriptParser.SwipeStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#swipeStmt}.
	 * @param ctx the parse tree
	 */
	void exitSwipeStmt(AscriptParser.SwipeStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#pinchStmt}.
	 * @param ctx the parse tree
	 */
	void enterPinchStmt(AscriptParser.PinchStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#pinchStmt}.
	 * @param ctx the parse tree
	 */
	void exitPinchStmt(AscriptParser.PinchStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#inputTextStmt}.
	 * @param ctx the parse tree
	 */
	void enterInputTextStmt(AscriptParser.InputTextStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#inputTextStmt}.
	 * @param ctx the parse tree
	 */
	void exitInputTextStmt(AscriptParser.InputTextStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#inputKeyeventStmt}.
	 * @param ctx the parse tree
	 */
	void enterInputKeyeventStmt(AscriptParser.InputKeyeventStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#inputKeyeventStmt}.
	 * @param ctx the parse tree
	 */
	void exitInputKeyeventStmt(AscriptParser.InputKeyeventStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#dumpUiStmt}.
	 * @param ctx the parse tree
	 */
	void enterDumpUiStmt(AscriptParser.DumpUiStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#dumpUiStmt}.
	 * @param ctx the parse tree
	 */
	void exitDumpUiStmt(AscriptParser.DumpUiStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#clickByTextStmt}.
	 * @param ctx the parse tree
	 */
	void enterClickByTextStmt(AscriptParser.ClickByTextStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#clickByTextStmt}.
	 * @param ctx the parse tree
	 */
	void exitClickByTextStmt(AscriptParser.ClickByTextStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#clickByPathStmt}.
	 * @param ctx the parse tree
	 */
	void enterClickByPathStmt(AscriptParser.ClickByPathStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#clickByPathStmt}.
	 * @param ctx the parse tree
	 */
	void exitClickByPathStmt(AscriptParser.ClickByPathStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#clickByResourceIdStmt}.
	 * @param ctx the parse tree
	 */
	void enterClickByResourceIdStmt(AscriptParser.ClickByResourceIdStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#clickByResourceIdStmt}.
	 * @param ctx the parse tree
	 */
	void exitClickByResourceIdStmt(AscriptParser.ClickByResourceIdStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#clickByContentDescStmt}.
	 * @param ctx the parse tree
	 */
	void enterClickByContentDescStmt(AscriptParser.ClickByContentDescStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#clickByContentDescStmt}.
	 * @param ctx the parse tree
	 */
	void exitClickByContentDescStmt(AscriptParser.ClickByContentDescStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#clickFromGroupStmt}.
	 * @param ctx the parse tree
	 */
	void enterClickFromGroupStmt(AscriptParser.ClickFromGroupStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#clickFromGroupStmt}.
	 * @param ctx the parse tree
	 */
	void exitClickFromGroupStmt(AscriptParser.ClickFromGroupStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#openActivityStmt}.
	 * @param ctx the parse tree
	 */
	void enterOpenActivityStmt(AscriptParser.OpenActivityStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#openActivityStmt}.
	 * @param ctx the parse tree
	 */
	void exitOpenActivityStmt(AscriptParser.OpenActivityStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#forceStopStmt}.
	 * @param ctx the parse tree
	 */
	void enterForceStopStmt(AscriptParser.ForceStopStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#forceStopStmt}.
	 * @param ctx the parse tree
	 */
	void exitForceStopStmt(AscriptParser.ForceStopStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#clearDataStmt}.
	 * @param ctx the parse tree
	 */
	void enterClearDataStmt(AscriptParser.ClearDataStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#clearDataStmt}.
	 * @param ctx the parse tree
	 */
	void exitClearDataStmt(AscriptParser.ClearDataStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#installApkStmt}.
	 * @param ctx the parse tree
	 */
	void enterInstallApkStmt(AscriptParser.InstallApkStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#installApkStmt}.
	 * @param ctx the parse tree
	 */
	void exitInstallApkStmt(AscriptParser.InstallApkStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#uninstallStmt}.
	 * @param ctx the parse tree
	 */
	void enterUninstallStmt(AscriptParser.UninstallStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#uninstallStmt}.
	 * @param ctx the parse tree
	 */
	void exitUninstallStmt(AscriptParser.UninstallStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#broadcastStmt}.
	 * @param ctx the parse tree
	 */
	void enterBroadcastStmt(AscriptParser.BroadcastStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#broadcastStmt}.
	 * @param ctx the parse tree
	 */
	void exitBroadcastStmt(AscriptParser.BroadcastStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#startServiceStmt}.
	 * @param ctx the parse tree
	 */
	void enterStartServiceStmt(AscriptParser.StartServiceStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#startServiceStmt}.
	 * @param ctx the parse tree
	 */
	void exitStartServiceStmt(AscriptParser.StartServiceStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#stopServiceStmt}.
	 * @param ctx the parse tree
	 */
	void enterStopServiceStmt(AscriptParser.StopServiceStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#stopServiceStmt}.
	 * @param ctx the parse tree
	 */
	void exitStopServiceStmt(AscriptParser.StopServiceStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#grantPermissionStmt}.
	 * @param ctx the parse tree
	 */
	void enterGrantPermissionStmt(AscriptParser.GrantPermissionStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#grantPermissionStmt}.
	 * @param ctx the parse tree
	 */
	void exitGrantPermissionStmt(AscriptParser.GrantPermissionStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#revokePermissionStmt}.
	 * @param ctx the parse tree
	 */
	void enterRevokePermissionStmt(AscriptParser.RevokePermissionStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#revokePermissionStmt}.
	 * @param ctx the parse tree
	 */
	void exitRevokePermissionStmt(AscriptParser.RevokePermissionStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#listPackagesStmt}.
	 * @param ctx the parse tree
	 */
	void enterListPackagesStmt(AscriptParser.ListPackagesStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#listPackagesStmt}.
	 * @param ctx the parse tree
	 */
	void exitListPackagesStmt(AscriptParser.ListPackagesStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#screenshotStmt}.
	 * @param ctx the parse tree
	 */
	void enterScreenshotStmt(AscriptParser.ScreenshotStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#screenshotStmt}.
	 * @param ctx the parse tree
	 */
	void exitScreenshotStmt(AscriptParser.ScreenshotStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#screenRecordStmt}.
	 * @param ctx the parse tree
	 */
	void enterScreenRecordStmt(AscriptParser.ScreenRecordStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#screenRecordStmt}.
	 * @param ctx the parse tree
	 */
	void exitScreenRecordStmt(AscriptParser.ScreenRecordStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#setPropStmt}.
	 * @param ctx the parse tree
	 */
	void enterSetPropStmt(AscriptParser.SetPropStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#setPropStmt}.
	 * @param ctx the parse tree
	 */
	void exitSetPropStmt(AscriptParser.SetPropStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#getPropStmt}.
	 * @param ctx the parse tree
	 */
	void enterGetPropStmt(AscriptParser.GetPropStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#getPropStmt}.
	 * @param ctx the parse tree
	 */
	void exitGetPropStmt(AscriptParser.GetPropStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#settingsPutStmt}.
	 * @param ctx the parse tree
	 */
	void enterSettingsPutStmt(AscriptParser.SettingsPutStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#settingsPutStmt}.
	 * @param ctx the parse tree
	 */
	void exitSettingsPutStmt(AscriptParser.SettingsPutStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#settingsGetStmt}.
	 * @param ctx the parse tree
	 */
	void enterSettingsGetStmt(AscriptParser.SettingsGetStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#settingsGetStmt}.
	 * @param ctx the parse tree
	 */
	void exitSettingsGetStmt(AscriptParser.SettingsGetStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#wmSizeStmt}.
	 * @param ctx the parse tree
	 */
	void enterWmSizeStmt(AscriptParser.WmSizeStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#wmSizeStmt}.
	 * @param ctx the parse tree
	 */
	void exitWmSizeStmt(AscriptParser.WmSizeStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#wmDensityStmt}.
	 * @param ctx the parse tree
	 */
	void enterWmDensityStmt(AscriptParser.WmDensityStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#wmDensityStmt}.
	 * @param ctx the parse tree
	 */
	void exitWmDensityStmt(AscriptParser.WmDensityStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#dumpsysStmt}.
	 * @param ctx the parse tree
	 */
	void enterDumpsysStmt(AscriptParser.DumpsysStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#dumpsysStmt}.
	 * @param ctx the parse tree
	 */
	void exitDumpsysStmt(AscriptParser.DumpsysStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#shellStmt}.
	 * @param ctx the parse tree
	 */
	void enterShellStmt(AscriptParser.ShellStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#shellStmt}.
	 * @param ctx the parse tree
	 */
	void exitShellStmt(AscriptParser.ShellStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#repeatStmt}.
	 * @param ctx the parse tree
	 */
	void enterRepeatStmt(AscriptParser.RepeatStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#repeatStmt}.
	 * @param ctx the parse tree
	 */
	void exitRepeatStmt(AscriptParser.RepeatStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#logStmt}.
	 * @param ctx the parse tree
	 */
	void enterLogStmt(AscriptParser.LogStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#logStmt}.
	 * @param ctx the parse tree
	 */
	void exitLogStmt(AscriptParser.LogStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#assertFoundTextStmt}.
	 * @param ctx the parse tree
	 */
	void enterAssertFoundTextStmt(AscriptParser.AssertFoundTextStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#assertFoundTextStmt}.
	 * @param ctx the parse tree
	 */
	void exitAssertFoundTextStmt(AscriptParser.AssertFoundTextStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#ifFoundTextStmt}.
	 * @param ctx the parse tree
	 */
	void enterIfFoundTextStmt(AscriptParser.IfFoundTextStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#ifFoundTextStmt}.
	 * @param ctx the parse tree
	 */
	void exitIfFoundTextStmt(AscriptParser.IfFoundTextStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#ifFoundPathStmt}.
	 * @param ctx the parse tree
	 */
	void enterIfFoundPathStmt(AscriptParser.IfFoundPathStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#ifFoundPathStmt}.
	 * @param ctx the parse tree
	 */
	void exitIfFoundPathStmt(AscriptParser.IfFoundPathStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#ifFoundResourceIdStmt}.
	 * @param ctx the parse tree
	 */
	void enterIfFoundResourceIdStmt(AscriptParser.IfFoundResourceIdStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#ifFoundResourceIdStmt}.
	 * @param ctx the parse tree
	 */
	void exitIfFoundResourceIdStmt(AscriptParser.IfFoundResourceIdStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#ifFoundContentDescStmt}.
	 * @param ctx the parse tree
	 */
	void enterIfFoundContentDescStmt(AscriptParser.IfFoundContentDescStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#ifFoundContentDescStmt}.
	 * @param ctx the parse tree
	 */
	void exitIfFoundContentDescStmt(AscriptParser.IfFoundContentDescStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link AscriptParser#ifFoundClickFromGroupStmt}.
	 * @param ctx the parse tree
	 */
	void enterIfFoundClickFromGroupStmt(AscriptParser.IfFoundClickFromGroupStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link AscriptParser#ifFoundClickFromGroupStmt}.
	 * @param ctx the parse tree
	 */
	void exitIfFoundClickFromGroupStmt(AscriptParser.IfFoundClickFromGroupStmtContext ctx);
}