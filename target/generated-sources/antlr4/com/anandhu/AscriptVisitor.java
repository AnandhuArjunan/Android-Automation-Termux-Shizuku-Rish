// Generated from com/anandhu/Ascript.g4 by ANTLR 4.13.1
package com.anandhu;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link AscriptParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface AscriptVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link AscriptParser#script}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitScript(AscriptParser.ScriptContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#header}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHeader(AscriptParser.HeaderContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(AscriptParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValue(AscriptParser.ValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock(AscriptParser.BlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#setVarStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSetVarStmt(AscriptParser.SetVarStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#ifStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStmt(AscriptParser.IfStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#whileStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhileStmt(AscriptParser.WhileStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code foundTextCond}
	 * labeled alternative in {@link AscriptParser#condition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFoundTextCond(AscriptParser.FoundTextCondContext ctx);
	/**
	 * Visit a parse tree produced by the {@code foundResIdCond}
	 * labeled alternative in {@link AscriptParser#condition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFoundResIdCond(AscriptParser.FoundResIdCondContext ctx);
	/**
	 * Visit a parse tree produced by the {@code foundContentDescCond}
	 * labeled alternative in {@link AscriptParser#condition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFoundContentDescCond(AscriptParser.FoundContentDescCondContext ctx);
	/**
	 * Visit a parse tree produced by the {@code notCond}
	 * labeled alternative in {@link AscriptParser#condition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNotCond(AscriptParser.NotCondContext ctx);
	/**
	 * Visit a parse tree produced by the {@code equalsCond}
	 * labeled alternative in {@link AscriptParser#condition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEqualsCond(AscriptParser.EqualsCondContext ctx);
	/**
	 * Visit a parse tree produced by the {@code notEqualsCond}
	 * labeled alternative in {@link AscriptParser#condition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNotEqualsCond(AscriptParser.NotEqualsCondContext ctx);
	/**
	 * Visit a parse tree produced by the {@code lessThanCond}
	 * labeled alternative in {@link AscriptParser#condition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLessThanCond(AscriptParser.LessThanCondContext ctx);
	/**
	 * Visit a parse tree produced by the {@code greaterThanCond}
	 * labeled alternative in {@link AscriptParser#condition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGreaterThanCond(AscriptParser.GreaterThanCondContext ctx);
	/**
	 * Visit a parse tree produced by the {@code lessEqualCond}
	 * labeled alternative in {@link AscriptParser#condition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLessEqualCond(AscriptParser.LessEqualCondContext ctx);
	/**
	 * Visit a parse tree produced by the {@code greaterEqualCond}
	 * labeled alternative in {@link AscriptParser#condition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGreaterEqualCond(AscriptParser.GreaterEqualCondContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#waitStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWaitStmt(AscriptParser.WaitStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#clickStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClickStmt(AscriptParser.ClickStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#longPressStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLongPressStmt(AscriptParser.LongPressStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#doubleTapStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDoubleTapStmt(AscriptParser.DoubleTapStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#swipeStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSwipeStmt(AscriptParser.SwipeStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#pinchStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPinchStmt(AscriptParser.PinchStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#inputTextStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInputTextStmt(AscriptParser.InputTextStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#inputKeyeventStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInputKeyeventStmt(AscriptParser.InputKeyeventStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#dumpUiStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDumpUiStmt(AscriptParser.DumpUiStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#clickByTextStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClickByTextStmt(AscriptParser.ClickByTextStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#clickByPathStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClickByPathStmt(AscriptParser.ClickByPathStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#clickByResourceIdStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClickByResourceIdStmt(AscriptParser.ClickByResourceIdStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#clickByContentDescStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClickByContentDescStmt(AscriptParser.ClickByContentDescStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#clickFromGroupStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClickFromGroupStmt(AscriptParser.ClickFromGroupStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#openActivityStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOpenActivityStmt(AscriptParser.OpenActivityStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#forceStopStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForceStopStmt(AscriptParser.ForceStopStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#clearDataStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClearDataStmt(AscriptParser.ClearDataStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#installApkStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstallApkStmt(AscriptParser.InstallApkStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#uninstallStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUninstallStmt(AscriptParser.UninstallStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#broadcastStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBroadcastStmt(AscriptParser.BroadcastStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#startServiceStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStartServiceStmt(AscriptParser.StartServiceStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#stopServiceStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStopServiceStmt(AscriptParser.StopServiceStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#grantPermissionStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGrantPermissionStmt(AscriptParser.GrantPermissionStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#revokePermissionStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRevokePermissionStmt(AscriptParser.RevokePermissionStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#listPackagesStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListPackagesStmt(AscriptParser.ListPackagesStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#screenshotStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitScreenshotStmt(AscriptParser.ScreenshotStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#screenRecordStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitScreenRecordStmt(AscriptParser.ScreenRecordStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#setPropStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSetPropStmt(AscriptParser.SetPropStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#getPropStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGetPropStmt(AscriptParser.GetPropStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#settingsPutStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSettingsPutStmt(AscriptParser.SettingsPutStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#settingsGetStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSettingsGetStmt(AscriptParser.SettingsGetStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#wmSizeStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWmSizeStmt(AscriptParser.WmSizeStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#wmDensityStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWmDensityStmt(AscriptParser.WmDensityStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#dumpsysStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDumpsysStmt(AscriptParser.DumpsysStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#shellStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShellStmt(AscriptParser.ShellStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#repeatStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRepeatStmt(AscriptParser.RepeatStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#logStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogStmt(AscriptParser.LogStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#assertFoundTextStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssertFoundTextStmt(AscriptParser.AssertFoundTextStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#ifFoundTextStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfFoundTextStmt(AscriptParser.IfFoundTextStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#ifFoundPathStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfFoundPathStmt(AscriptParser.IfFoundPathStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#ifFoundResourceIdStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfFoundResourceIdStmt(AscriptParser.IfFoundResourceIdStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#ifFoundContentDescStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfFoundContentDescStmt(AscriptParser.IfFoundContentDescStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link AscriptParser#ifFoundClickFromGroupStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfFoundClickFromGroupStmt(AscriptParser.IfFoundClickFromGroupStmtContext ctx);
}