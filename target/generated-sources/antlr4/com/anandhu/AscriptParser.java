// Generated from com/anandhu/Ascript.g4 by ANTLR 4.13.1
package com.anandhu;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class AscriptParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		T__9=10, T__10=11, T__11=12, T__12=13, T__13=14, T__14=15, T__15=16, T__16=17, 
		T__17=18, T__18=19, T__19=20, T__20=21, T__21=22, T__22=23, T__23=24, 
		T__24=25, T__25=26, T__26=27, T__27=28, T__28=29, T__29=30, T__30=31, 
		T__31=32, T__32=33, T__33=34, T__34=35, T__35=36, T__36=37, T__37=38, 
		T__38=39, T__39=40, T__40=41, T__41=42, T__42=43, T__43=44, T__44=45, 
		T__45=46, T__46=47, T__47=48, T__48=49, T__49=50, T__50=51, BOOLEAN=52, 
		EQ=53, NEQ=54, LTE=55, GTE=56, LT=57, GT=58, VARREF=59, STRING=60, INT=61, 
		WS=62, COMMENT=63, BLOCK_COMMENT=64;
	public static final int
		RULE_script = 0, RULE_header = 1, RULE_statement = 2, RULE_value = 3, 
		RULE_block = 4, RULE_setVarStmt = 5, RULE_ifStmt = 6, RULE_whileStmt = 7, 
		RULE_condition = 8, RULE_waitStmt = 9, RULE_clickStmt = 10, RULE_longPressStmt = 11, 
		RULE_doubleTapStmt = 12, RULE_swipeStmt = 13, RULE_pinchStmt = 14, RULE_inputTextStmt = 15, 
		RULE_inputKeyeventStmt = 16, RULE_dumpUiStmt = 17, RULE_clickByTextStmt = 18, 
		RULE_clickByPathStmt = 19, RULE_clickByResourceIdStmt = 20, RULE_clickByContentDescStmt = 21, 
		RULE_clickFromGroupStmt = 22, RULE_openActivityStmt = 23, RULE_forceStopStmt = 24, 
		RULE_clearDataStmt = 25, RULE_installApkStmt = 26, RULE_uninstallStmt = 27, 
		RULE_broadcastStmt = 28, RULE_startServiceStmt = 29, RULE_stopServiceStmt = 30, 
		RULE_grantPermissionStmt = 31, RULE_revokePermissionStmt = 32, RULE_listPackagesStmt = 33, 
		RULE_screenshotStmt = 34, RULE_screenRecordStmt = 35, RULE_setPropStmt = 36, 
		RULE_getPropStmt = 37, RULE_settingsPutStmt = 38, RULE_settingsGetStmt = 39, 
		RULE_wmSizeStmt = 40, RULE_wmDensityStmt = 41, RULE_dumpsysStmt = 42, 
		RULE_shellStmt = 43, RULE_repeatStmt = 44, RULE_logStmt = 45, RULE_assertFoundTextStmt = 46, 
		RULE_ifFoundTextStmt = 47, RULE_ifFoundPathStmt = 48, RULE_ifFoundResourceIdStmt = 49, 
		RULE_ifFoundContentDescStmt = 50, RULE_ifFoundClickFromGroupStmt = 51;
	private static String[] makeRuleNames() {
		return new String[] {
			"script", "header", "statement", "value", "block", "setVarStmt", "ifStmt", 
			"whileStmt", "condition", "waitStmt", "clickStmt", "longPressStmt", "doubleTapStmt", 
			"swipeStmt", "pinchStmt", "inputTextStmt", "inputKeyeventStmt", "dumpUiStmt", 
			"clickByTextStmt", "clickByPathStmt", "clickByResourceIdStmt", "clickByContentDescStmt", 
			"clickFromGroupStmt", "openActivityStmt", "forceStopStmt", "clearDataStmt", 
			"installApkStmt", "uninstallStmt", "broadcastStmt", "startServiceStmt", 
			"stopServiceStmt", "grantPermissionStmt", "revokePermissionStmt", "listPackagesStmt", 
			"screenshotStmt", "screenRecordStmt", "setPropStmt", "getPropStmt", "settingsPutStmt", 
			"settingsGetStmt", "wmSizeStmt", "wmDensityStmt", "dumpsysStmt", "shellStmt", 
			"repeatStmt", "logStmt", "assertFoundTextStmt", "ifFoundTextStmt", "ifFoundPathStmt", 
			"ifFoundResourceIdStmt", "ifFoundContentDescStmt", "ifFoundClickFromGroupStmt"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'STOP_ON_FAIL'", "'{'", "'}'", "'SET'", "'IF'", "'ELSE'", "'WHILE'", 
			"'FOUND_TEXT'", "'FOUND_RESOURCE_ID'", "'FOUND_CONTENT_DESC'", "'NOT'", 
			"'WAIT'", "'CLICK'", "'LONG_PRESS'", "'DOUBLE_TAP'", "'SWIPE'", "'PINCH'", 
			"'INPUT'", "'KEYEVENT'", "'DUMP_UI'", "'CLICK_BY_TEXT'", "'CLICK_BY_PATH'", 
			"'CLICK_BY_RESOURCE_ID'", "'CLICK_BY_CONTENT_DESC'", "'CLICK_FROM_GROUP'", 
			"'OPEN_ACTIVITY'", "'FORCE_STOP'", "'CLEAR_DATA'", "'INSTALL_APK'", "'UNINSTALL'", 
			"'BROADCAST'", "'START_SERVICE'", "'STOP_SERVICE'", "'GRANT_PERMISSION'", 
			"'REVOKE_PERMISSION'", "'LIST_PACKAGES'", "'SCREENSHOT'", "'SCREEN_RECORD'", 
			"'SET_PROP'", "'GET_PROP'", "'SETTINGS_PUT'", "'SETTINGS_GET'", "'WM_SIZE'", 
			"'WM_DENSITY'", "'DUMPSYS'", "'SHELL'", "'REPEAT'", "'LOG'", "'ASSERT_FOUND_TEXT'", 
			"'IFFOUND'", "'IFNOT'", null, "'=='", "'!='", "'<='", "'>='", "'<'", 
			"'>'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, "BOOLEAN", "EQ", "NEQ", "LTE", "GTE", "LT", "GT", 
			"VARREF", "STRING", "INT", "WS", "COMMENT", "BLOCK_COMMENT"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "Ascript.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public AscriptParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ScriptContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(AscriptParser.EOF, 0); }
		public HeaderContext header() {
			return getRuleContext(HeaderContext.class,0);
		}
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public ScriptContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_script; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterScript(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitScript(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitScript(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ScriptContext script() throws RecognitionException {
		ScriptContext _localctx = new ScriptContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_script);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(105);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__0) {
				{
				setState(104);
				header();
				}
			}

			setState(110);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2251799813157040L) != 0)) {
				{
				{
				setState(107);
				statement();
				}
				}
				setState(112);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(113);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HeaderContext extends ParserRuleContext {
		public TerminalNode BOOLEAN() { return getToken(AscriptParser.BOOLEAN, 0); }
		public HeaderContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_header; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterHeader(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitHeader(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitHeader(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HeaderContext header() throws RecognitionException {
		HeaderContext _localctx = new HeaderContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_header);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(115);
			match(T__0);
			setState(116);
			match(BOOLEAN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementContext extends ParserRuleContext {
		public WaitStmtContext waitStmt() {
			return getRuleContext(WaitStmtContext.class,0);
		}
		public DumpUiStmtContext dumpUiStmt() {
			return getRuleContext(DumpUiStmtContext.class,0);
		}
		public ClickByTextStmtContext clickByTextStmt() {
			return getRuleContext(ClickByTextStmtContext.class,0);
		}
		public ClickByPathStmtContext clickByPathStmt() {
			return getRuleContext(ClickByPathStmtContext.class,0);
		}
		public ClickByResourceIdStmtContext clickByResourceIdStmt() {
			return getRuleContext(ClickByResourceIdStmtContext.class,0);
		}
		public ClickByContentDescStmtContext clickByContentDescStmt() {
			return getRuleContext(ClickByContentDescStmtContext.class,0);
		}
		public ClickFromGroupStmtContext clickFromGroupStmt() {
			return getRuleContext(ClickFromGroupStmtContext.class,0);
		}
		public OpenActivityStmtContext openActivityStmt() {
			return getRuleContext(OpenActivityStmtContext.class,0);
		}
		public SwipeStmtContext swipeStmt() {
			return getRuleContext(SwipeStmtContext.class,0);
		}
		public ClickStmtContext clickStmt() {
			return getRuleContext(ClickStmtContext.class,0);
		}
		public LongPressStmtContext longPressStmt() {
			return getRuleContext(LongPressStmtContext.class,0);
		}
		public DoubleTapStmtContext doubleTapStmt() {
			return getRuleContext(DoubleTapStmtContext.class,0);
		}
		public InputTextStmtContext inputTextStmt() {
			return getRuleContext(InputTextStmtContext.class,0);
		}
		public InputKeyeventStmtContext inputKeyeventStmt() {
			return getRuleContext(InputKeyeventStmtContext.class,0);
		}
		public ScreenshotStmtContext screenshotStmt() {
			return getRuleContext(ScreenshotStmtContext.class,0);
		}
		public ScreenRecordStmtContext screenRecordStmt() {
			return getRuleContext(ScreenRecordStmtContext.class,0);
		}
		public BroadcastStmtContext broadcastStmt() {
			return getRuleContext(BroadcastStmtContext.class,0);
		}
		public StartServiceStmtContext startServiceStmt() {
			return getRuleContext(StartServiceStmtContext.class,0);
		}
		public StopServiceStmtContext stopServiceStmt() {
			return getRuleContext(StopServiceStmtContext.class,0);
		}
		public ForceStopStmtContext forceStopStmt() {
			return getRuleContext(ForceStopStmtContext.class,0);
		}
		public ClearDataStmtContext clearDataStmt() {
			return getRuleContext(ClearDataStmtContext.class,0);
		}
		public InstallApkStmtContext installApkStmt() {
			return getRuleContext(InstallApkStmtContext.class,0);
		}
		public UninstallStmtContext uninstallStmt() {
			return getRuleContext(UninstallStmtContext.class,0);
		}
		public GrantPermissionStmtContext grantPermissionStmt() {
			return getRuleContext(GrantPermissionStmtContext.class,0);
		}
		public RevokePermissionStmtContext revokePermissionStmt() {
			return getRuleContext(RevokePermissionStmtContext.class,0);
		}
		public ListPackagesStmtContext listPackagesStmt() {
			return getRuleContext(ListPackagesStmtContext.class,0);
		}
		public DumpsysStmtContext dumpsysStmt() {
			return getRuleContext(DumpsysStmtContext.class,0);
		}
		public SetPropStmtContext setPropStmt() {
			return getRuleContext(SetPropStmtContext.class,0);
		}
		public GetPropStmtContext getPropStmt() {
			return getRuleContext(GetPropStmtContext.class,0);
		}
		public SettingsPutStmtContext settingsPutStmt() {
			return getRuleContext(SettingsPutStmtContext.class,0);
		}
		public SettingsGetStmtContext settingsGetStmt() {
			return getRuleContext(SettingsGetStmtContext.class,0);
		}
		public WmSizeStmtContext wmSizeStmt() {
			return getRuleContext(WmSizeStmtContext.class,0);
		}
		public WmDensityStmtContext wmDensityStmt() {
			return getRuleContext(WmDensityStmtContext.class,0);
		}
		public ShellStmtContext shellStmt() {
			return getRuleContext(ShellStmtContext.class,0);
		}
		public PinchStmtContext pinchStmt() {
			return getRuleContext(PinchStmtContext.class,0);
		}
		public IfFoundTextStmtContext ifFoundTextStmt() {
			return getRuleContext(IfFoundTextStmtContext.class,0);
		}
		public IfFoundPathStmtContext ifFoundPathStmt() {
			return getRuleContext(IfFoundPathStmtContext.class,0);
		}
		public IfFoundResourceIdStmtContext ifFoundResourceIdStmt() {
			return getRuleContext(IfFoundResourceIdStmtContext.class,0);
		}
		public IfFoundContentDescStmtContext ifFoundContentDescStmt() {
			return getRuleContext(IfFoundContentDescStmtContext.class,0);
		}
		public IfFoundClickFromGroupStmtContext ifFoundClickFromGroupStmt() {
			return getRuleContext(IfFoundClickFromGroupStmtContext.class,0);
		}
		public RepeatStmtContext repeatStmt() {
			return getRuleContext(RepeatStmtContext.class,0);
		}
		public LogStmtContext logStmt() {
			return getRuleContext(LogStmtContext.class,0);
		}
		public AssertFoundTextStmtContext assertFoundTextStmt() {
			return getRuleContext(AssertFoundTextStmtContext.class,0);
		}
		public SetVarStmtContext setVarStmt() {
			return getRuleContext(SetVarStmtContext.class,0);
		}
		public IfStmtContext ifStmt() {
			return getRuleContext(IfStmtContext.class,0);
		}
		public WhileStmtContext whileStmt() {
			return getRuleContext(WhileStmtContext.class,0);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_statement);
		try {
			setState(164);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,2,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(118);
				waitStmt();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(119);
				dumpUiStmt();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(120);
				clickByTextStmt();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(121);
				clickByPathStmt();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(122);
				clickByResourceIdStmt();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(123);
				clickByContentDescStmt();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(124);
				clickFromGroupStmt();
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(125);
				openActivityStmt();
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(126);
				swipeStmt();
				}
				break;
			case 10:
				enterOuterAlt(_localctx, 10);
				{
				setState(127);
				clickStmt();
				}
				break;
			case 11:
				enterOuterAlt(_localctx, 11);
				{
				setState(128);
				longPressStmt();
				}
				break;
			case 12:
				enterOuterAlt(_localctx, 12);
				{
				setState(129);
				doubleTapStmt();
				}
				break;
			case 13:
				enterOuterAlt(_localctx, 13);
				{
				setState(130);
				inputTextStmt();
				}
				break;
			case 14:
				enterOuterAlt(_localctx, 14);
				{
				setState(131);
				inputKeyeventStmt();
				}
				break;
			case 15:
				enterOuterAlt(_localctx, 15);
				{
				setState(132);
				screenshotStmt();
				}
				break;
			case 16:
				enterOuterAlt(_localctx, 16);
				{
				setState(133);
				screenRecordStmt();
				}
				break;
			case 17:
				enterOuterAlt(_localctx, 17);
				{
				setState(134);
				broadcastStmt();
				}
				break;
			case 18:
				enterOuterAlt(_localctx, 18);
				{
				setState(135);
				startServiceStmt();
				}
				break;
			case 19:
				enterOuterAlt(_localctx, 19);
				{
				setState(136);
				stopServiceStmt();
				}
				break;
			case 20:
				enterOuterAlt(_localctx, 20);
				{
				setState(137);
				forceStopStmt();
				}
				break;
			case 21:
				enterOuterAlt(_localctx, 21);
				{
				setState(138);
				clearDataStmt();
				}
				break;
			case 22:
				enterOuterAlt(_localctx, 22);
				{
				setState(139);
				installApkStmt();
				}
				break;
			case 23:
				enterOuterAlt(_localctx, 23);
				{
				setState(140);
				uninstallStmt();
				}
				break;
			case 24:
				enterOuterAlt(_localctx, 24);
				{
				setState(141);
				grantPermissionStmt();
				}
				break;
			case 25:
				enterOuterAlt(_localctx, 25);
				{
				setState(142);
				revokePermissionStmt();
				}
				break;
			case 26:
				enterOuterAlt(_localctx, 26);
				{
				setState(143);
				listPackagesStmt();
				}
				break;
			case 27:
				enterOuterAlt(_localctx, 27);
				{
				setState(144);
				dumpsysStmt();
				}
				break;
			case 28:
				enterOuterAlt(_localctx, 28);
				{
				setState(145);
				setPropStmt();
				}
				break;
			case 29:
				enterOuterAlt(_localctx, 29);
				{
				setState(146);
				getPropStmt();
				}
				break;
			case 30:
				enterOuterAlt(_localctx, 30);
				{
				setState(147);
				settingsPutStmt();
				}
				break;
			case 31:
				enterOuterAlt(_localctx, 31);
				{
				setState(148);
				settingsGetStmt();
				}
				break;
			case 32:
				enterOuterAlt(_localctx, 32);
				{
				setState(149);
				wmSizeStmt();
				}
				break;
			case 33:
				enterOuterAlt(_localctx, 33);
				{
				setState(150);
				wmDensityStmt();
				}
				break;
			case 34:
				enterOuterAlt(_localctx, 34);
				{
				setState(151);
				shellStmt();
				}
				break;
			case 35:
				enterOuterAlt(_localctx, 35);
				{
				setState(152);
				pinchStmt();
				}
				break;
			case 36:
				enterOuterAlt(_localctx, 36);
				{
				setState(153);
				ifFoundTextStmt();
				}
				break;
			case 37:
				enterOuterAlt(_localctx, 37);
				{
				setState(154);
				ifFoundPathStmt();
				}
				break;
			case 38:
				enterOuterAlt(_localctx, 38);
				{
				setState(155);
				ifFoundResourceIdStmt();
				}
				break;
			case 39:
				enterOuterAlt(_localctx, 39);
				{
				setState(156);
				ifFoundContentDescStmt();
				}
				break;
			case 40:
				enterOuterAlt(_localctx, 40);
				{
				setState(157);
				ifFoundClickFromGroupStmt();
				}
				break;
			case 41:
				enterOuterAlt(_localctx, 41);
				{
				setState(158);
				repeatStmt();
				}
				break;
			case 42:
				enterOuterAlt(_localctx, 42);
				{
				setState(159);
				logStmt();
				}
				break;
			case 43:
				enterOuterAlt(_localctx, 43);
				{
				setState(160);
				assertFoundTextStmt();
				}
				break;
			case 44:
				enterOuterAlt(_localctx, 44);
				{
				setState(161);
				setVarStmt();
				}
				break;
			case 45:
				enterOuterAlt(_localctx, 45);
				{
				setState(162);
				ifStmt();
				}
				break;
			case 46:
				enterOuterAlt(_localctx, 46);
				{
				setState(163);
				whileStmt();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ValueContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(AscriptParser.STRING, 0); }
		public TerminalNode INT() { return getToken(AscriptParser.INT, 0); }
		public TerminalNode VARREF() { return getToken(AscriptParser.VARREF, 0); }
		public ValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_value; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValueContext value() throws RecognitionException {
		ValueContext _localctx = new ValueContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_value);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(166);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 4035225266123964416L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BlockContext extends ParserRuleContext {
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public BlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_block; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BlockContext block() throws RecognitionException {
		BlockContext _localctx = new BlockContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_block);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(168);
			match(T__1);
			setState(172);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2251799813157040L) != 0)) {
				{
				{
				setState(169);
				statement();
				}
				}
				setState(174);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(175);
			match(T__2);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SetVarStmtContext extends ParserRuleContext {
		public TerminalNode VARREF() { return getToken(AscriptParser.VARREF, 0); }
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public SetVarStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_setVarStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterSetVarStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitSetVarStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitSetVarStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SetVarStmtContext setVarStmt() throws RecognitionException {
		SetVarStmtContext _localctx = new SetVarStmtContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_setVarStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(177);
			match(T__3);
			setState(178);
			match(VARREF);
			setState(179);
			value();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IfStmtContext extends ParserRuleContext {
		public ConditionContext condition() {
			return getRuleContext(ConditionContext.class,0);
		}
		public List<BlockContext> block() {
			return getRuleContexts(BlockContext.class);
		}
		public BlockContext block(int i) {
			return getRuleContext(BlockContext.class,i);
		}
		public IfStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterIfStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitIfStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitIfStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IfStmtContext ifStmt() throws RecognitionException {
		IfStmtContext _localctx = new IfStmtContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_ifStmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(181);
			match(T__4);
			setState(182);
			condition();
			setState(183);
			block();
			setState(186);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__5) {
				{
				setState(184);
				match(T__5);
				setState(185);
				block();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class WhileStmtContext extends ParserRuleContext {
		public ConditionContext condition() {
			return getRuleContext(ConditionContext.class,0);
		}
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public WhileStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_whileStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterWhileStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitWhileStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitWhileStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final WhileStmtContext whileStmt() throws RecognitionException {
		WhileStmtContext _localctx = new WhileStmtContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_whileStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(188);
			match(T__6);
			setState(189);
			condition();
			setState(190);
			block();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ConditionContext extends ParserRuleContext {
		public ConditionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_condition; }
	 
		public ConditionContext() { }
		public void copyFrom(ConditionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class GreaterThanCondContext extends ConditionContext {
		public List<ValueContext> value() {
			return getRuleContexts(ValueContext.class);
		}
		public ValueContext value(int i) {
			return getRuleContext(ValueContext.class,i);
		}
		public TerminalNode GT() { return getToken(AscriptParser.GT, 0); }
		public GreaterThanCondContext(ConditionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterGreaterThanCond(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitGreaterThanCond(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitGreaterThanCond(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LessEqualCondContext extends ConditionContext {
		public List<ValueContext> value() {
			return getRuleContexts(ValueContext.class);
		}
		public ValueContext value(int i) {
			return getRuleContext(ValueContext.class,i);
		}
		public TerminalNode LTE() { return getToken(AscriptParser.LTE, 0); }
		public LessEqualCondContext(ConditionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterLessEqualCond(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitLessEqualCond(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitLessEqualCond(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class EqualsCondContext extends ConditionContext {
		public List<ValueContext> value() {
			return getRuleContexts(ValueContext.class);
		}
		public ValueContext value(int i) {
			return getRuleContext(ValueContext.class,i);
		}
		public TerminalNode EQ() { return getToken(AscriptParser.EQ, 0); }
		public EqualsCondContext(ConditionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterEqualsCond(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitEqualsCond(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitEqualsCond(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FoundTextCondContext extends ConditionContext {
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public FoundTextCondContext(ConditionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterFoundTextCond(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitFoundTextCond(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitFoundTextCond(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LessThanCondContext extends ConditionContext {
		public List<ValueContext> value() {
			return getRuleContexts(ValueContext.class);
		}
		public ValueContext value(int i) {
			return getRuleContext(ValueContext.class,i);
		}
		public TerminalNode LT() { return getToken(AscriptParser.LT, 0); }
		public LessThanCondContext(ConditionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterLessThanCond(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitLessThanCond(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitLessThanCond(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class GreaterEqualCondContext extends ConditionContext {
		public List<ValueContext> value() {
			return getRuleContexts(ValueContext.class);
		}
		public ValueContext value(int i) {
			return getRuleContext(ValueContext.class,i);
		}
		public TerminalNode GTE() { return getToken(AscriptParser.GTE, 0); }
		public GreaterEqualCondContext(ConditionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterGreaterEqualCond(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitGreaterEqualCond(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitGreaterEqualCond(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FoundResIdCondContext extends ConditionContext {
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public FoundResIdCondContext(ConditionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterFoundResIdCond(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitFoundResIdCond(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitFoundResIdCond(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FoundContentDescCondContext extends ConditionContext {
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public FoundContentDescCondContext(ConditionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterFoundContentDescCond(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitFoundContentDescCond(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitFoundContentDescCond(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NotCondContext extends ConditionContext {
		public ConditionContext condition() {
			return getRuleContext(ConditionContext.class,0);
		}
		public NotCondContext(ConditionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterNotCond(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitNotCond(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitNotCond(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NotEqualsCondContext extends ConditionContext {
		public List<ValueContext> value() {
			return getRuleContexts(ValueContext.class);
		}
		public ValueContext value(int i) {
			return getRuleContext(ValueContext.class,i);
		}
		public TerminalNode NEQ() { return getToken(AscriptParser.NEQ, 0); }
		public NotEqualsCondContext(ConditionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterNotEqualsCond(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitNotEqualsCond(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitNotEqualsCond(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ConditionContext condition() throws RecognitionException {
		ConditionContext _localctx = new ConditionContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_condition);
		try {
			setState(224);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,5,_ctx) ) {
			case 1:
				_localctx = new FoundTextCondContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(192);
				match(T__7);
				setState(193);
				value();
				}
				break;
			case 2:
				_localctx = new FoundResIdCondContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(194);
				match(T__8);
				setState(195);
				value();
				}
				break;
			case 3:
				_localctx = new FoundContentDescCondContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(196);
				match(T__9);
				setState(197);
				value();
				}
				break;
			case 4:
				_localctx = new NotCondContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(198);
				match(T__10);
				setState(199);
				condition();
				}
				break;
			case 5:
				_localctx = new EqualsCondContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(200);
				value();
				setState(201);
				match(EQ);
				setState(202);
				value();
				}
				break;
			case 6:
				_localctx = new NotEqualsCondContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(204);
				value();
				setState(205);
				match(NEQ);
				setState(206);
				value();
				}
				break;
			case 7:
				_localctx = new LessThanCondContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(208);
				value();
				setState(209);
				match(LT);
				setState(210);
				value();
				}
				break;
			case 8:
				_localctx = new GreaterThanCondContext(_localctx);
				enterOuterAlt(_localctx, 8);
				{
				setState(212);
				value();
				setState(213);
				match(GT);
				setState(214);
				value();
				}
				break;
			case 9:
				_localctx = new LessEqualCondContext(_localctx);
				enterOuterAlt(_localctx, 9);
				{
				setState(216);
				value();
				setState(217);
				match(LTE);
				setState(218);
				value();
				}
				break;
			case 10:
				_localctx = new GreaterEqualCondContext(_localctx);
				enterOuterAlt(_localctx, 10);
				{
				setState(220);
				value();
				setState(221);
				match(GTE);
				setState(222);
				value();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class WaitStmtContext extends ParserRuleContext {
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public WaitStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_waitStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterWaitStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitWaitStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitWaitStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final WaitStmtContext waitStmt() throws RecognitionException {
		WaitStmtContext _localctx = new WaitStmtContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_waitStmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(226);
			match(T__11);
			setState(228);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 4035225266123964416L) != 0)) {
				{
				setState(227);
				value();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClickStmtContext extends ParserRuleContext {
		public List<TerminalNode> INT() { return getTokens(AscriptParser.INT); }
		public TerminalNode INT(int i) {
			return getToken(AscriptParser.INT, i);
		}
		public ClickStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_clickStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterClickStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitClickStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitClickStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClickStmtContext clickStmt() throws RecognitionException {
		ClickStmtContext _localctx = new ClickStmtContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_clickStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(230);
			match(T__12);
			setState(231);
			match(INT);
			setState(232);
			match(INT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LongPressStmtContext extends ParserRuleContext {
		public List<TerminalNode> INT() { return getTokens(AscriptParser.INT); }
		public TerminalNode INT(int i) {
			return getToken(AscriptParser.INT, i);
		}
		public LongPressStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_longPressStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterLongPressStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitLongPressStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitLongPressStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LongPressStmtContext longPressStmt() throws RecognitionException {
		LongPressStmtContext _localctx = new LongPressStmtContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_longPressStmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(234);
			match(T__13);
			setState(235);
			match(INT);
			setState(236);
			match(INT);
			setState(238);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==INT) {
				{
				setState(237);
				match(INT);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DoubleTapStmtContext extends ParserRuleContext {
		public List<TerminalNode> INT() { return getTokens(AscriptParser.INT); }
		public TerminalNode INT(int i) {
			return getToken(AscriptParser.INT, i);
		}
		public DoubleTapStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_doubleTapStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterDoubleTapStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitDoubleTapStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitDoubleTapStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DoubleTapStmtContext doubleTapStmt() throws RecognitionException {
		DoubleTapStmtContext _localctx = new DoubleTapStmtContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_doubleTapStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(240);
			match(T__14);
			setState(241);
			match(INT);
			setState(242);
			match(INT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SwipeStmtContext extends ParserRuleContext {
		public List<TerminalNode> INT() { return getTokens(AscriptParser.INT); }
		public TerminalNode INT(int i) {
			return getToken(AscriptParser.INT, i);
		}
		public SwipeStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_swipeStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterSwipeStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitSwipeStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitSwipeStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SwipeStmtContext swipeStmt() throws RecognitionException {
		SwipeStmtContext _localctx = new SwipeStmtContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_swipeStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(244);
			match(T__15);
			setState(245);
			match(INT);
			setState(246);
			match(INT);
			setState(247);
			match(INT);
			setState(248);
			match(INT);
			setState(249);
			match(INT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PinchStmtContext extends ParserRuleContext {
		public List<TerminalNode> INT() { return getTokens(AscriptParser.INT); }
		public TerminalNode INT(int i) {
			return getToken(AscriptParser.INT, i);
		}
		public TerminalNode STRING() { return getToken(AscriptParser.STRING, 0); }
		public PinchStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pinchStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterPinchStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitPinchStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitPinchStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PinchStmtContext pinchStmt() throws RecognitionException {
		PinchStmtContext _localctx = new PinchStmtContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_pinchStmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(251);
			match(T__16);
			setState(252);
			match(INT);
			setState(253);
			match(INT);
			setState(254);
			match(STRING);
			setState(256);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==INT) {
				{
				setState(255);
				match(INT);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InputTextStmtContext extends ParserRuleContext {
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public InputTextStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_inputTextStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterInputTextStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitInputTextStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitInputTextStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InputTextStmtContext inputTextStmt() throws RecognitionException {
		InputTextStmtContext _localctx = new InputTextStmtContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_inputTextStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(258);
			match(T__17);
			setState(259);
			value();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InputKeyeventStmtContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(AscriptParser.STRING, 0); }
		public InputKeyeventStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_inputKeyeventStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterInputKeyeventStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitInputKeyeventStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitInputKeyeventStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InputKeyeventStmtContext inputKeyeventStmt() throws RecognitionException {
		InputKeyeventStmtContext _localctx = new InputKeyeventStmtContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_inputKeyeventStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(261);
			match(T__17);
			setState(262);
			match(T__18);
			setState(263);
			match(STRING);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DumpUiStmtContext extends ParserRuleContext {
		public DumpUiStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_dumpUiStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterDumpUiStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitDumpUiStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitDumpUiStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DumpUiStmtContext dumpUiStmt() throws RecognitionException {
		DumpUiStmtContext _localctx = new DumpUiStmtContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_dumpUiStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(265);
			match(T__19);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClickByTextStmtContext extends ParserRuleContext {
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public ClickByTextStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_clickByTextStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterClickByTextStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitClickByTextStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitClickByTextStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClickByTextStmtContext clickByTextStmt() throws RecognitionException {
		ClickByTextStmtContext _localctx = new ClickByTextStmtContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_clickByTextStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(267);
			match(T__20);
			setState(268);
			value();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClickByPathStmtContext extends ParserRuleContext {
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public ClickByPathStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_clickByPathStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterClickByPathStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitClickByPathStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitClickByPathStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClickByPathStmtContext clickByPathStmt() throws RecognitionException {
		ClickByPathStmtContext _localctx = new ClickByPathStmtContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_clickByPathStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(270);
			match(T__21);
			setState(271);
			value();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClickByResourceIdStmtContext extends ParserRuleContext {
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public ClickByResourceIdStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_clickByResourceIdStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterClickByResourceIdStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitClickByResourceIdStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitClickByResourceIdStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClickByResourceIdStmtContext clickByResourceIdStmt() throws RecognitionException {
		ClickByResourceIdStmtContext _localctx = new ClickByResourceIdStmtContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_clickByResourceIdStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(273);
			match(T__22);
			setState(274);
			value();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClickByContentDescStmtContext extends ParserRuleContext {
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public ClickByContentDescStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_clickByContentDescStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterClickByContentDescStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitClickByContentDescStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitClickByContentDescStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClickByContentDescStmtContext clickByContentDescStmt() throws RecognitionException {
		ClickByContentDescStmtContext _localctx = new ClickByContentDescStmtContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_clickByContentDescStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(276);
			match(T__23);
			setState(277);
			value();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClickFromGroupStmtContext extends ParserRuleContext {
		public List<TerminalNode> STRING() { return getTokens(AscriptParser.STRING); }
		public TerminalNode STRING(int i) {
			return getToken(AscriptParser.STRING, i);
		}
		public ClickFromGroupStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_clickFromGroupStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterClickFromGroupStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitClickFromGroupStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitClickFromGroupStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClickFromGroupStmtContext clickFromGroupStmt() throws RecognitionException {
		ClickFromGroupStmtContext _localctx = new ClickFromGroupStmtContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_clickFromGroupStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(279);
			match(T__24);
			setState(280);
			match(STRING);
			setState(281);
			match(STRING);
			setState(282);
			match(STRING);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class OpenActivityStmtContext extends ParserRuleContext {
		public List<ValueContext> value() {
			return getRuleContexts(ValueContext.class);
		}
		public ValueContext value(int i) {
			return getRuleContext(ValueContext.class,i);
		}
		public OpenActivityStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_openActivityStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterOpenActivityStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitOpenActivityStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitOpenActivityStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final OpenActivityStmtContext openActivityStmt() throws RecognitionException {
		OpenActivityStmtContext _localctx = new OpenActivityStmtContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_openActivityStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(284);
			match(T__25);
			setState(285);
			value();
			setState(286);
			value();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForceStopStmtContext extends ParserRuleContext {
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public ForceStopStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forceStopStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterForceStopStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitForceStopStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitForceStopStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ForceStopStmtContext forceStopStmt() throws RecognitionException {
		ForceStopStmtContext _localctx = new ForceStopStmtContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_forceStopStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(288);
			match(T__26);
			setState(289);
			value();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClearDataStmtContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(AscriptParser.STRING, 0); }
		public ClearDataStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_clearDataStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterClearDataStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitClearDataStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitClearDataStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClearDataStmtContext clearDataStmt() throws RecognitionException {
		ClearDataStmtContext _localctx = new ClearDataStmtContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_clearDataStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(291);
			match(T__27);
			setState(292);
			match(STRING);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InstallApkStmtContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(AscriptParser.STRING, 0); }
		public InstallApkStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_installApkStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterInstallApkStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitInstallApkStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitInstallApkStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InstallApkStmtContext installApkStmt() throws RecognitionException {
		InstallApkStmtContext _localctx = new InstallApkStmtContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_installApkStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(294);
			match(T__28);
			setState(295);
			match(STRING);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class UninstallStmtContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(AscriptParser.STRING, 0); }
		public UninstallStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_uninstallStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterUninstallStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitUninstallStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitUninstallStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final UninstallStmtContext uninstallStmt() throws RecognitionException {
		UninstallStmtContext _localctx = new UninstallStmtContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_uninstallStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(297);
			match(T__29);
			setState(298);
			match(STRING);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BroadcastStmtContext extends ParserRuleContext {
		public List<TerminalNode> STRING() { return getTokens(AscriptParser.STRING); }
		public TerminalNode STRING(int i) {
			return getToken(AscriptParser.STRING, i);
		}
		public BroadcastStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_broadcastStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterBroadcastStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitBroadcastStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitBroadcastStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BroadcastStmtContext broadcastStmt() throws RecognitionException {
		BroadcastStmtContext _localctx = new BroadcastStmtContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_broadcastStmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(300);
			match(T__30);
			setState(301);
			match(STRING);
			setState(306);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==STRING) {
				{
				{
				setState(302);
				match(STRING);
				setState(303);
				match(STRING);
				}
				}
				setState(308);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StartServiceStmtContext extends ParserRuleContext {
		public List<TerminalNode> STRING() { return getTokens(AscriptParser.STRING); }
		public TerminalNode STRING(int i) {
			return getToken(AscriptParser.STRING, i);
		}
		public StartServiceStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_startServiceStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterStartServiceStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitStartServiceStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitStartServiceStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StartServiceStmtContext startServiceStmt() throws RecognitionException {
		StartServiceStmtContext _localctx = new StartServiceStmtContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_startServiceStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(309);
			match(T__31);
			setState(310);
			match(STRING);
			setState(311);
			match(STRING);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StopServiceStmtContext extends ParserRuleContext {
		public List<TerminalNode> STRING() { return getTokens(AscriptParser.STRING); }
		public TerminalNode STRING(int i) {
			return getToken(AscriptParser.STRING, i);
		}
		public StopServiceStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_stopServiceStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterStopServiceStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitStopServiceStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitStopServiceStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StopServiceStmtContext stopServiceStmt() throws RecognitionException {
		StopServiceStmtContext _localctx = new StopServiceStmtContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_stopServiceStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(313);
			match(T__32);
			setState(314);
			match(STRING);
			setState(315);
			match(STRING);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class GrantPermissionStmtContext extends ParserRuleContext {
		public List<TerminalNode> STRING() { return getTokens(AscriptParser.STRING); }
		public TerminalNode STRING(int i) {
			return getToken(AscriptParser.STRING, i);
		}
		public GrantPermissionStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_grantPermissionStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterGrantPermissionStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitGrantPermissionStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitGrantPermissionStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final GrantPermissionStmtContext grantPermissionStmt() throws RecognitionException {
		GrantPermissionStmtContext _localctx = new GrantPermissionStmtContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_grantPermissionStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(317);
			match(T__33);
			setState(318);
			match(STRING);
			setState(319);
			match(STRING);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RevokePermissionStmtContext extends ParserRuleContext {
		public List<TerminalNode> STRING() { return getTokens(AscriptParser.STRING); }
		public TerminalNode STRING(int i) {
			return getToken(AscriptParser.STRING, i);
		}
		public RevokePermissionStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_revokePermissionStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterRevokePermissionStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitRevokePermissionStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitRevokePermissionStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RevokePermissionStmtContext revokePermissionStmt() throws RecognitionException {
		RevokePermissionStmtContext _localctx = new RevokePermissionStmtContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_revokePermissionStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(321);
			match(T__34);
			setState(322);
			match(STRING);
			setState(323);
			match(STRING);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ListPackagesStmtContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(AscriptParser.STRING, 0); }
		public ListPackagesStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_listPackagesStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterListPackagesStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitListPackagesStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitListPackagesStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ListPackagesStmtContext listPackagesStmt() throws RecognitionException {
		ListPackagesStmtContext _localctx = new ListPackagesStmtContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_listPackagesStmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(325);
			match(T__35);
			setState(327);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==STRING) {
				{
				setState(326);
				match(STRING);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ScreenshotStmtContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(AscriptParser.STRING, 0); }
		public ScreenshotStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_screenshotStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterScreenshotStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitScreenshotStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitScreenshotStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ScreenshotStmtContext screenshotStmt() throws RecognitionException {
		ScreenshotStmtContext _localctx = new ScreenshotStmtContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_screenshotStmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(329);
			match(T__36);
			setState(331);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==STRING) {
				{
				setState(330);
				match(STRING);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ScreenRecordStmtContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(AscriptParser.STRING, 0); }
		public TerminalNode INT() { return getToken(AscriptParser.INT, 0); }
		public ScreenRecordStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_screenRecordStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterScreenRecordStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitScreenRecordStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitScreenRecordStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ScreenRecordStmtContext screenRecordStmt() throws RecognitionException {
		ScreenRecordStmtContext _localctx = new ScreenRecordStmtContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_screenRecordStmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(333);
			match(T__37);
			setState(335);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==STRING) {
				{
				setState(334);
				match(STRING);
				}
			}

			setState(338);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==INT) {
				{
				setState(337);
				match(INT);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SetPropStmtContext extends ParserRuleContext {
		public List<TerminalNode> STRING() { return getTokens(AscriptParser.STRING); }
		public TerminalNode STRING(int i) {
			return getToken(AscriptParser.STRING, i);
		}
		public SetPropStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_setPropStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterSetPropStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitSetPropStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitSetPropStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SetPropStmtContext setPropStmt() throws RecognitionException {
		SetPropStmtContext _localctx = new SetPropStmtContext(_ctx, getState());
		enterRule(_localctx, 72, RULE_setPropStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(340);
			match(T__38);
			setState(341);
			match(STRING);
			setState(342);
			match(STRING);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class GetPropStmtContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(AscriptParser.STRING, 0); }
		public GetPropStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_getPropStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterGetPropStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitGetPropStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitGetPropStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final GetPropStmtContext getPropStmt() throws RecognitionException {
		GetPropStmtContext _localctx = new GetPropStmtContext(_ctx, getState());
		enterRule(_localctx, 74, RULE_getPropStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(344);
			match(T__39);
			setState(345);
			match(STRING);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SettingsPutStmtContext extends ParserRuleContext {
		public List<TerminalNode> STRING() { return getTokens(AscriptParser.STRING); }
		public TerminalNode STRING(int i) {
			return getToken(AscriptParser.STRING, i);
		}
		public SettingsPutStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_settingsPutStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterSettingsPutStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitSettingsPutStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitSettingsPutStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SettingsPutStmtContext settingsPutStmt() throws RecognitionException {
		SettingsPutStmtContext _localctx = new SettingsPutStmtContext(_ctx, getState());
		enterRule(_localctx, 76, RULE_settingsPutStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(347);
			match(T__40);
			setState(348);
			match(STRING);
			setState(349);
			match(STRING);
			setState(350);
			match(STRING);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SettingsGetStmtContext extends ParserRuleContext {
		public List<TerminalNode> STRING() { return getTokens(AscriptParser.STRING); }
		public TerminalNode STRING(int i) {
			return getToken(AscriptParser.STRING, i);
		}
		public SettingsGetStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_settingsGetStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterSettingsGetStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitSettingsGetStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitSettingsGetStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SettingsGetStmtContext settingsGetStmt() throws RecognitionException {
		SettingsGetStmtContext _localctx = new SettingsGetStmtContext(_ctx, getState());
		enterRule(_localctx, 78, RULE_settingsGetStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(352);
			match(T__41);
			setState(353);
			match(STRING);
			setState(354);
			match(STRING);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class WmSizeStmtContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(AscriptParser.STRING, 0); }
		public WmSizeStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_wmSizeStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterWmSizeStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitWmSizeStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitWmSizeStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final WmSizeStmtContext wmSizeStmt() throws RecognitionException {
		WmSizeStmtContext _localctx = new WmSizeStmtContext(_ctx, getState());
		enterRule(_localctx, 80, RULE_wmSizeStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(356);
			match(T__42);
			setState(357);
			match(STRING);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class WmDensityStmtContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(AscriptParser.STRING, 0); }
		public WmDensityStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_wmDensityStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterWmDensityStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitWmDensityStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitWmDensityStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final WmDensityStmtContext wmDensityStmt() throws RecognitionException {
		WmDensityStmtContext _localctx = new WmDensityStmtContext(_ctx, getState());
		enterRule(_localctx, 82, RULE_wmDensityStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(359);
			match(T__43);
			setState(360);
			match(STRING);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DumpsysStmtContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(AscriptParser.STRING, 0); }
		public DumpsysStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_dumpsysStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterDumpsysStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitDumpsysStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitDumpsysStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DumpsysStmtContext dumpsysStmt() throws RecognitionException {
		DumpsysStmtContext _localctx = new DumpsysStmtContext(_ctx, getState());
		enterRule(_localctx, 84, RULE_dumpsysStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(362);
			match(T__44);
			setState(363);
			match(STRING);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ShellStmtContext extends ParserRuleContext {
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public ShellStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_shellStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterShellStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitShellStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitShellStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ShellStmtContext shellStmt() throws RecognitionException {
		ShellStmtContext _localctx = new ShellStmtContext(_ctx, getState());
		enterRule(_localctx, 86, RULE_shellStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(365);
			match(T__45);
			setState(366);
			value();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RepeatStmtContext extends ParserRuleContext {
		public TerminalNode INT() { return getToken(AscriptParser.INT, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public RepeatStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_repeatStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterRepeatStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitRepeatStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitRepeatStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RepeatStmtContext repeatStmt() throws RecognitionException {
		RepeatStmtContext _localctx = new RepeatStmtContext(_ctx, getState());
		enterRule(_localctx, 88, RULE_repeatStmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(368);
			match(T__46);
			setState(369);
			match(INT);
			setState(370);
			match(T__1);
			setState(374);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2251799813157040L) != 0)) {
				{
				{
				setState(371);
				statement();
				}
				}
				setState(376);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(377);
			match(T__2);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LogStmtContext extends ParserRuleContext {
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public LogStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_logStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterLogStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitLogStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitLogStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LogStmtContext logStmt() throws RecognitionException {
		LogStmtContext _localctx = new LogStmtContext(_ctx, getState());
		enterRule(_localctx, 90, RULE_logStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(379);
			match(T__47);
			setState(380);
			value();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AssertFoundTextStmtContext extends ParserRuleContext {
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public AssertFoundTextStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assertFoundTextStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterAssertFoundTextStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitAssertFoundTextStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitAssertFoundTextStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AssertFoundTextStmtContext assertFoundTextStmt() throws RecognitionException {
		AssertFoundTextStmtContext _localctx = new AssertFoundTextStmtContext(_ctx, getState());
		enterRule(_localctx, 92, RULE_assertFoundTextStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(382);
			match(T__48);
			setState(383);
			value();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IfFoundTextStmtContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(AscriptParser.STRING, 0); }
		public SwipeStmtContext swipeStmt() {
			return getRuleContext(SwipeStmtContext.class,0);
		}
		public IfFoundTextStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifFoundTextStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterIfFoundTextStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitIfFoundTextStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitIfFoundTextStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IfFoundTextStmtContext ifFoundTextStmt() throws RecognitionException {
		IfFoundTextStmtContext _localctx = new IfFoundTextStmtContext(_ctx, getState());
		enterRule(_localctx, 94, RULE_ifFoundTextStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(385);
			match(T__49);
			setState(386);
			match(T__20);
			setState(387);
			match(STRING);
			setState(388);
			match(T__50);
			setState(389);
			swipeStmt();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IfFoundPathStmtContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(AscriptParser.STRING, 0); }
		public SwipeStmtContext swipeStmt() {
			return getRuleContext(SwipeStmtContext.class,0);
		}
		public IfFoundPathStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifFoundPathStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterIfFoundPathStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitIfFoundPathStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitIfFoundPathStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IfFoundPathStmtContext ifFoundPathStmt() throws RecognitionException {
		IfFoundPathStmtContext _localctx = new IfFoundPathStmtContext(_ctx, getState());
		enterRule(_localctx, 96, RULE_ifFoundPathStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(391);
			match(T__49);
			setState(392);
			match(T__21);
			setState(393);
			match(STRING);
			setState(394);
			match(T__50);
			setState(395);
			swipeStmt();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IfFoundResourceIdStmtContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(AscriptParser.STRING, 0); }
		public SwipeStmtContext swipeStmt() {
			return getRuleContext(SwipeStmtContext.class,0);
		}
		public IfFoundResourceIdStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifFoundResourceIdStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterIfFoundResourceIdStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitIfFoundResourceIdStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitIfFoundResourceIdStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IfFoundResourceIdStmtContext ifFoundResourceIdStmt() throws RecognitionException {
		IfFoundResourceIdStmtContext _localctx = new IfFoundResourceIdStmtContext(_ctx, getState());
		enterRule(_localctx, 98, RULE_ifFoundResourceIdStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(397);
			match(T__49);
			setState(398);
			match(T__22);
			setState(399);
			match(STRING);
			setState(400);
			match(T__50);
			setState(401);
			swipeStmt();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IfFoundContentDescStmtContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(AscriptParser.STRING, 0); }
		public SwipeStmtContext swipeStmt() {
			return getRuleContext(SwipeStmtContext.class,0);
		}
		public IfFoundContentDescStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifFoundContentDescStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterIfFoundContentDescStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitIfFoundContentDescStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitIfFoundContentDescStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IfFoundContentDescStmtContext ifFoundContentDescStmt() throws RecognitionException {
		IfFoundContentDescStmtContext _localctx = new IfFoundContentDescStmtContext(_ctx, getState());
		enterRule(_localctx, 100, RULE_ifFoundContentDescStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(403);
			match(T__49);
			setState(404);
			match(T__23);
			setState(405);
			match(STRING);
			setState(406);
			match(T__50);
			setState(407);
			swipeStmt();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IfFoundClickFromGroupStmtContext extends ParserRuleContext {
		public List<TerminalNode> STRING() { return getTokens(AscriptParser.STRING); }
		public TerminalNode STRING(int i) {
			return getToken(AscriptParser.STRING, i);
		}
		public SwipeStmtContext swipeStmt() {
			return getRuleContext(SwipeStmtContext.class,0);
		}
		public IfFoundClickFromGroupStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifFoundClickFromGroupStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).enterIfFoundClickFromGroupStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AscriptListener ) ((AscriptListener)listener).exitIfFoundClickFromGroupStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AscriptVisitor ) return ((AscriptVisitor<? extends T>)visitor).visitIfFoundClickFromGroupStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IfFoundClickFromGroupStmtContext ifFoundClickFromGroupStmt() throws RecognitionException {
		IfFoundClickFromGroupStmtContext _localctx = new IfFoundClickFromGroupStmtContext(_ctx, getState());
		enterRule(_localctx, 102, RULE_ifFoundClickFromGroupStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(409);
			match(T__49);
			setState(410);
			match(T__24);
			setState(411);
			match(STRING);
			setState(412);
			match(STRING);
			setState(413);
			match(STRING);
			setState(414);
			match(T__50);
			setState(415);
			swipeStmt();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001@\u01a2\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007\u001e"+
		"\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007!\u0002\"\u0007\"\u0002"+
		"#\u0007#\u0002$\u0007$\u0002%\u0007%\u0002&\u0007&\u0002\'\u0007\'\u0002"+
		"(\u0007(\u0002)\u0007)\u0002*\u0007*\u0002+\u0007+\u0002,\u0007,\u0002"+
		"-\u0007-\u0002.\u0007.\u0002/\u0007/\u00020\u00070\u00021\u00071\u0002"+
		"2\u00072\u00023\u00073\u0001\u0000\u0003\u0000j\b\u0000\u0001\u0000\u0005"+
		"\u0000m\b\u0000\n\u0000\f\u0000p\t\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0003\u0002\u00a5\b\u0002\u0001\u0003\u0001\u0003\u0001\u0004\u0001"+
		"\u0004\u0005\u0004\u00ab\b\u0004\n\u0004\f\u0004\u00ae\t\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0003\u0006\u00bb\b\u0006"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0003\b\u00e1\b\b\u0001\t\u0001\t\u0003\t\u00e5\b\t"+
		"\u0001\n\u0001\n\u0001\n\u0001\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001"+
		"\u000b\u0003\u000b\u00ef\b\u000b\u0001\f\u0001\f\u0001\f\u0001\f\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\u000e\u0001\u000e"+
		"\u0001\u000e\u0001\u000e\u0001\u000e\u0003\u000e\u0101\b\u000e\u0001\u000f"+
		"\u0001\u000f\u0001\u000f\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0011\u0001\u0011\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0013"+
		"\u0001\u0013\u0001\u0013\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0015"+
		"\u0001\u0015\u0001\u0015\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016"+
		"\u0001\u0016\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0018"+
		"\u0001\u0018\u0001\u0018\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u001a"+
		"\u0001\u001a\u0001\u001a\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001c"+
		"\u0001\u001c\u0001\u001c\u0001\u001c\u0005\u001c\u0131\b\u001c\n\u001c"+
		"\f\u001c\u0134\t\u001c\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d"+
		"\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001f\u0001\u001f"+
		"\u0001\u001f\u0001\u001f\u0001 \u0001 \u0001 \u0001 \u0001!\u0001!\u0003"+
		"!\u0148\b!\u0001\"\u0001\"\u0003\"\u014c\b\"\u0001#\u0001#\u0003#\u0150"+
		"\b#\u0001#\u0003#\u0153\b#\u0001$\u0001$\u0001$\u0001$\u0001%\u0001%\u0001"+
		"%\u0001&\u0001&\u0001&\u0001&\u0001&\u0001\'\u0001\'\u0001\'\u0001\'\u0001"+
		"(\u0001(\u0001(\u0001)\u0001)\u0001)\u0001*\u0001*\u0001*\u0001+\u0001"+
		"+\u0001+\u0001,\u0001,\u0001,\u0001,\u0005,\u0175\b,\n,\f,\u0178\t,\u0001"+
		",\u0001,\u0001-\u0001-\u0001-\u0001.\u0001.\u0001.\u0001/\u0001/\u0001"+
		"/\u0001/\u0001/\u0001/\u00010\u00010\u00010\u00010\u00010\u00010\u0001"+
		"1\u00011\u00011\u00011\u00011\u00011\u00012\u00012\u00012\u00012\u0001"+
		"2\u00012\u00013\u00013\u00013\u00013\u00013\u00013\u00013\u00013\u0001"+
		"3\u0000\u00004\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016"+
		"\u0018\u001a\u001c\u001e \"$&(*,.02468:<>@BDFHJLNPRTVXZ\\^`bdf\u0000\u0001"+
		"\u0001\u0000;=\u01b0\u0000i\u0001\u0000\u0000\u0000\u0002s\u0001\u0000"+
		"\u0000\u0000\u0004\u00a4\u0001\u0000\u0000\u0000\u0006\u00a6\u0001\u0000"+
		"\u0000\u0000\b\u00a8\u0001\u0000\u0000\u0000\n\u00b1\u0001\u0000\u0000"+
		"\u0000\f\u00b5\u0001\u0000\u0000\u0000\u000e\u00bc\u0001\u0000\u0000\u0000"+
		"\u0010\u00e0\u0001\u0000\u0000\u0000\u0012\u00e2\u0001\u0000\u0000\u0000"+
		"\u0014\u00e6\u0001\u0000\u0000\u0000\u0016\u00ea\u0001\u0000\u0000\u0000"+
		"\u0018\u00f0\u0001\u0000\u0000\u0000\u001a\u00f4\u0001\u0000\u0000\u0000"+
		"\u001c\u00fb\u0001\u0000\u0000\u0000\u001e\u0102\u0001\u0000\u0000\u0000"+
		" \u0105\u0001\u0000\u0000\u0000\"\u0109\u0001\u0000\u0000\u0000$\u010b"+
		"\u0001\u0000\u0000\u0000&\u010e\u0001\u0000\u0000\u0000(\u0111\u0001\u0000"+
		"\u0000\u0000*\u0114\u0001\u0000\u0000\u0000,\u0117\u0001\u0000\u0000\u0000"+
		".\u011c\u0001\u0000\u0000\u00000\u0120\u0001\u0000\u0000\u00002\u0123"+
		"\u0001\u0000\u0000\u00004\u0126\u0001\u0000\u0000\u00006\u0129\u0001\u0000"+
		"\u0000\u00008\u012c\u0001\u0000\u0000\u0000:\u0135\u0001\u0000\u0000\u0000"+
		"<\u0139\u0001\u0000\u0000\u0000>\u013d\u0001\u0000\u0000\u0000@\u0141"+
		"\u0001\u0000\u0000\u0000B\u0145\u0001\u0000\u0000\u0000D\u0149\u0001\u0000"+
		"\u0000\u0000F\u014d\u0001\u0000\u0000\u0000H\u0154\u0001\u0000\u0000\u0000"+
		"J\u0158\u0001\u0000\u0000\u0000L\u015b\u0001\u0000\u0000\u0000N\u0160"+
		"\u0001\u0000\u0000\u0000P\u0164\u0001\u0000\u0000\u0000R\u0167\u0001\u0000"+
		"\u0000\u0000T\u016a\u0001\u0000\u0000\u0000V\u016d\u0001\u0000\u0000\u0000"+
		"X\u0170\u0001\u0000\u0000\u0000Z\u017b\u0001\u0000\u0000\u0000\\\u017e"+
		"\u0001\u0000\u0000\u0000^\u0181\u0001\u0000\u0000\u0000`\u0187\u0001\u0000"+
		"\u0000\u0000b\u018d\u0001\u0000\u0000\u0000d\u0193\u0001\u0000\u0000\u0000"+
		"f\u0199\u0001\u0000\u0000\u0000hj\u0003\u0002\u0001\u0000ih\u0001\u0000"+
		"\u0000\u0000ij\u0001\u0000\u0000\u0000jn\u0001\u0000\u0000\u0000km\u0003"+
		"\u0004\u0002\u0000lk\u0001\u0000\u0000\u0000mp\u0001\u0000\u0000\u0000"+
		"nl\u0001\u0000\u0000\u0000no\u0001\u0000\u0000\u0000oq\u0001\u0000\u0000"+
		"\u0000pn\u0001\u0000\u0000\u0000qr\u0005\u0000\u0000\u0001r\u0001\u0001"+
		"\u0000\u0000\u0000st\u0005\u0001\u0000\u0000tu\u00054\u0000\u0000u\u0003"+
		"\u0001\u0000\u0000\u0000v\u00a5\u0003\u0012\t\u0000w\u00a5\u0003\"\u0011"+
		"\u0000x\u00a5\u0003$\u0012\u0000y\u00a5\u0003&\u0013\u0000z\u00a5\u0003"+
		"(\u0014\u0000{\u00a5\u0003*\u0015\u0000|\u00a5\u0003,\u0016\u0000}\u00a5"+
		"\u0003.\u0017\u0000~\u00a5\u0003\u001a\r\u0000\u007f\u00a5\u0003\u0014"+
		"\n\u0000\u0080\u00a5\u0003\u0016\u000b\u0000\u0081\u00a5\u0003\u0018\f"+
		"\u0000\u0082\u00a5\u0003\u001e\u000f\u0000\u0083\u00a5\u0003 \u0010\u0000"+
		"\u0084\u00a5\u0003D\"\u0000\u0085\u00a5\u0003F#\u0000\u0086\u00a5\u0003"+
		"8\u001c\u0000\u0087\u00a5\u0003:\u001d\u0000\u0088\u00a5\u0003<\u001e"+
		"\u0000\u0089\u00a5\u00030\u0018\u0000\u008a\u00a5\u00032\u0019\u0000\u008b"+
		"\u00a5\u00034\u001a\u0000\u008c\u00a5\u00036\u001b\u0000\u008d\u00a5\u0003"+
		">\u001f\u0000\u008e\u00a5\u0003@ \u0000\u008f\u00a5\u0003B!\u0000\u0090"+
		"\u00a5\u0003T*\u0000\u0091\u00a5\u0003H$\u0000\u0092\u00a5\u0003J%\u0000"+
		"\u0093\u00a5\u0003L&\u0000\u0094\u00a5\u0003N\'\u0000\u0095\u00a5\u0003"+
		"P(\u0000\u0096\u00a5\u0003R)\u0000\u0097\u00a5\u0003V+\u0000\u0098\u00a5"+
		"\u0003\u001c\u000e\u0000\u0099\u00a5\u0003^/\u0000\u009a\u00a5\u0003`"+
		"0\u0000\u009b\u00a5\u0003b1\u0000\u009c\u00a5\u0003d2\u0000\u009d\u00a5"+
		"\u0003f3\u0000\u009e\u00a5\u0003X,\u0000\u009f\u00a5\u0003Z-\u0000\u00a0"+
		"\u00a5\u0003\\.\u0000\u00a1\u00a5\u0003\n\u0005\u0000\u00a2\u00a5\u0003"+
		"\f\u0006\u0000\u00a3\u00a5\u0003\u000e\u0007\u0000\u00a4v\u0001\u0000"+
		"\u0000\u0000\u00a4w\u0001\u0000\u0000\u0000\u00a4x\u0001\u0000\u0000\u0000"+
		"\u00a4y\u0001\u0000\u0000\u0000\u00a4z\u0001\u0000\u0000\u0000\u00a4{"+
		"\u0001\u0000\u0000\u0000\u00a4|\u0001\u0000\u0000\u0000\u00a4}\u0001\u0000"+
		"\u0000\u0000\u00a4~\u0001\u0000\u0000\u0000\u00a4\u007f\u0001\u0000\u0000"+
		"\u0000\u00a4\u0080\u0001\u0000\u0000\u0000\u00a4\u0081\u0001\u0000\u0000"+
		"\u0000\u00a4\u0082\u0001\u0000\u0000\u0000\u00a4\u0083\u0001\u0000\u0000"+
		"\u0000\u00a4\u0084\u0001\u0000\u0000\u0000\u00a4\u0085\u0001\u0000\u0000"+
		"\u0000\u00a4\u0086\u0001\u0000\u0000\u0000\u00a4\u0087\u0001\u0000\u0000"+
		"\u0000\u00a4\u0088\u0001\u0000\u0000\u0000\u00a4\u0089\u0001\u0000\u0000"+
		"\u0000\u00a4\u008a\u0001\u0000\u0000\u0000\u00a4\u008b\u0001\u0000\u0000"+
		"\u0000\u00a4\u008c\u0001\u0000\u0000\u0000\u00a4\u008d\u0001\u0000\u0000"+
		"\u0000\u00a4\u008e\u0001\u0000\u0000\u0000\u00a4\u008f\u0001\u0000\u0000"+
		"\u0000\u00a4\u0090\u0001\u0000\u0000\u0000\u00a4\u0091\u0001\u0000\u0000"+
		"\u0000\u00a4\u0092\u0001\u0000\u0000\u0000\u00a4\u0093\u0001\u0000\u0000"+
		"\u0000\u00a4\u0094\u0001\u0000\u0000\u0000\u00a4\u0095\u0001\u0000\u0000"+
		"\u0000\u00a4\u0096\u0001\u0000\u0000\u0000\u00a4\u0097\u0001\u0000\u0000"+
		"\u0000\u00a4\u0098\u0001\u0000\u0000\u0000\u00a4\u0099\u0001\u0000\u0000"+
		"\u0000\u00a4\u009a\u0001\u0000\u0000\u0000\u00a4\u009b\u0001\u0000\u0000"+
		"\u0000\u00a4\u009c\u0001\u0000\u0000\u0000\u00a4\u009d\u0001\u0000\u0000"+
		"\u0000\u00a4\u009e\u0001\u0000\u0000\u0000\u00a4\u009f\u0001\u0000\u0000"+
		"\u0000\u00a4\u00a0\u0001\u0000\u0000\u0000\u00a4\u00a1\u0001\u0000\u0000"+
		"\u0000\u00a4\u00a2\u0001\u0000\u0000\u0000\u00a4\u00a3\u0001\u0000\u0000"+
		"\u0000\u00a5\u0005\u0001\u0000\u0000\u0000\u00a6\u00a7\u0007\u0000\u0000"+
		"\u0000\u00a7\u0007\u0001\u0000\u0000\u0000\u00a8\u00ac\u0005\u0002\u0000"+
		"\u0000\u00a9\u00ab\u0003\u0004\u0002\u0000\u00aa\u00a9\u0001\u0000\u0000"+
		"\u0000\u00ab\u00ae\u0001\u0000\u0000\u0000\u00ac\u00aa\u0001\u0000\u0000"+
		"\u0000\u00ac\u00ad\u0001\u0000\u0000\u0000\u00ad\u00af\u0001\u0000\u0000"+
		"\u0000\u00ae\u00ac\u0001\u0000\u0000\u0000\u00af\u00b0\u0005\u0003\u0000"+
		"\u0000\u00b0\t\u0001\u0000\u0000\u0000\u00b1\u00b2\u0005\u0004\u0000\u0000"+
		"\u00b2\u00b3\u0005;\u0000\u0000\u00b3\u00b4\u0003\u0006\u0003\u0000\u00b4"+
		"\u000b\u0001\u0000\u0000\u0000\u00b5\u00b6\u0005\u0005\u0000\u0000\u00b6"+
		"\u00b7\u0003\u0010\b\u0000\u00b7\u00ba\u0003\b\u0004\u0000\u00b8\u00b9"+
		"\u0005\u0006\u0000\u0000\u00b9\u00bb\u0003\b\u0004\u0000\u00ba\u00b8\u0001"+
		"\u0000\u0000\u0000\u00ba\u00bb\u0001\u0000\u0000\u0000\u00bb\r\u0001\u0000"+
		"\u0000\u0000\u00bc\u00bd\u0005\u0007\u0000\u0000\u00bd\u00be\u0003\u0010"+
		"\b\u0000\u00be\u00bf\u0003\b\u0004\u0000\u00bf\u000f\u0001\u0000\u0000"+
		"\u0000\u00c0\u00c1\u0005\b\u0000\u0000\u00c1\u00e1\u0003\u0006\u0003\u0000"+
		"\u00c2\u00c3\u0005\t\u0000\u0000\u00c3\u00e1\u0003\u0006\u0003\u0000\u00c4"+
		"\u00c5\u0005\n\u0000\u0000\u00c5\u00e1\u0003\u0006\u0003\u0000\u00c6\u00c7"+
		"\u0005\u000b\u0000\u0000\u00c7\u00e1\u0003\u0010\b\u0000\u00c8\u00c9\u0003"+
		"\u0006\u0003\u0000\u00c9\u00ca\u00055\u0000\u0000\u00ca\u00cb\u0003\u0006"+
		"\u0003\u0000\u00cb\u00e1\u0001\u0000\u0000\u0000\u00cc\u00cd\u0003\u0006"+
		"\u0003\u0000\u00cd\u00ce\u00056\u0000\u0000\u00ce\u00cf\u0003\u0006\u0003"+
		"\u0000\u00cf\u00e1\u0001\u0000\u0000\u0000\u00d0\u00d1\u0003\u0006\u0003"+
		"\u0000\u00d1\u00d2\u00059\u0000\u0000\u00d2\u00d3\u0003\u0006\u0003\u0000"+
		"\u00d3\u00e1\u0001\u0000\u0000\u0000\u00d4\u00d5\u0003\u0006\u0003\u0000"+
		"\u00d5\u00d6\u0005:\u0000\u0000\u00d6\u00d7\u0003\u0006\u0003\u0000\u00d7"+
		"\u00e1\u0001\u0000\u0000\u0000\u00d8\u00d9\u0003\u0006\u0003\u0000\u00d9"+
		"\u00da\u00057\u0000\u0000\u00da\u00db\u0003\u0006\u0003\u0000\u00db\u00e1"+
		"\u0001\u0000\u0000\u0000\u00dc\u00dd\u0003\u0006\u0003\u0000\u00dd\u00de"+
		"\u00058\u0000\u0000\u00de\u00df\u0003\u0006\u0003\u0000\u00df\u00e1\u0001"+
		"\u0000\u0000\u0000\u00e0\u00c0\u0001\u0000\u0000\u0000\u00e0\u00c2\u0001"+
		"\u0000\u0000\u0000\u00e0\u00c4\u0001\u0000\u0000\u0000\u00e0\u00c6\u0001"+
		"\u0000\u0000\u0000\u00e0\u00c8\u0001\u0000\u0000\u0000\u00e0\u00cc\u0001"+
		"\u0000\u0000\u0000\u00e0\u00d0\u0001\u0000\u0000\u0000\u00e0\u00d4\u0001"+
		"\u0000\u0000\u0000\u00e0\u00d8\u0001\u0000\u0000\u0000\u00e0\u00dc\u0001"+
		"\u0000\u0000\u0000\u00e1\u0011\u0001\u0000\u0000\u0000\u00e2\u00e4\u0005"+
		"\f\u0000\u0000\u00e3\u00e5\u0003\u0006\u0003\u0000\u00e4\u00e3\u0001\u0000"+
		"\u0000\u0000\u00e4\u00e5\u0001\u0000\u0000\u0000\u00e5\u0013\u0001\u0000"+
		"\u0000\u0000\u00e6\u00e7\u0005\r\u0000\u0000\u00e7\u00e8\u0005=\u0000"+
		"\u0000\u00e8\u00e9\u0005=\u0000\u0000\u00e9\u0015\u0001\u0000\u0000\u0000"+
		"\u00ea\u00eb\u0005\u000e\u0000\u0000\u00eb\u00ec\u0005=\u0000\u0000\u00ec"+
		"\u00ee\u0005=\u0000\u0000\u00ed\u00ef\u0005=\u0000\u0000\u00ee\u00ed\u0001"+
		"\u0000\u0000\u0000\u00ee\u00ef\u0001\u0000\u0000\u0000\u00ef\u0017\u0001"+
		"\u0000\u0000\u0000\u00f0\u00f1\u0005\u000f\u0000\u0000\u00f1\u00f2\u0005"+
		"=\u0000\u0000\u00f2\u00f3\u0005=\u0000\u0000\u00f3\u0019\u0001\u0000\u0000"+
		"\u0000\u00f4\u00f5\u0005\u0010\u0000\u0000\u00f5\u00f6\u0005=\u0000\u0000"+
		"\u00f6\u00f7\u0005=\u0000\u0000\u00f7\u00f8\u0005=\u0000\u0000\u00f8\u00f9"+
		"\u0005=\u0000\u0000\u00f9\u00fa\u0005=\u0000\u0000\u00fa\u001b\u0001\u0000"+
		"\u0000\u0000\u00fb\u00fc\u0005\u0011\u0000\u0000\u00fc\u00fd\u0005=\u0000"+
		"\u0000\u00fd\u00fe\u0005=\u0000\u0000\u00fe\u0100\u0005<\u0000\u0000\u00ff"+
		"\u0101\u0005=\u0000\u0000\u0100\u00ff\u0001\u0000\u0000\u0000\u0100\u0101"+
		"\u0001\u0000\u0000\u0000\u0101\u001d\u0001\u0000\u0000\u0000\u0102\u0103"+
		"\u0005\u0012\u0000\u0000\u0103\u0104\u0003\u0006\u0003\u0000\u0104\u001f"+
		"\u0001\u0000\u0000\u0000\u0105\u0106\u0005\u0012\u0000\u0000\u0106\u0107"+
		"\u0005\u0013\u0000\u0000\u0107\u0108\u0005<\u0000\u0000\u0108!\u0001\u0000"+
		"\u0000\u0000\u0109\u010a\u0005\u0014\u0000\u0000\u010a#\u0001\u0000\u0000"+
		"\u0000\u010b\u010c\u0005\u0015\u0000\u0000\u010c\u010d\u0003\u0006\u0003"+
		"\u0000\u010d%\u0001\u0000\u0000\u0000\u010e\u010f\u0005\u0016\u0000\u0000"+
		"\u010f\u0110\u0003\u0006\u0003\u0000\u0110\'\u0001\u0000\u0000\u0000\u0111"+
		"\u0112\u0005\u0017\u0000\u0000\u0112\u0113\u0003\u0006\u0003\u0000\u0113"+
		")\u0001\u0000\u0000\u0000\u0114\u0115\u0005\u0018\u0000\u0000\u0115\u0116"+
		"\u0003\u0006\u0003\u0000\u0116+\u0001\u0000\u0000\u0000\u0117\u0118\u0005"+
		"\u0019\u0000\u0000\u0118\u0119\u0005<\u0000\u0000\u0119\u011a\u0005<\u0000"+
		"\u0000\u011a\u011b\u0005<\u0000\u0000\u011b-\u0001\u0000\u0000\u0000\u011c"+
		"\u011d\u0005\u001a\u0000\u0000\u011d\u011e\u0003\u0006\u0003\u0000\u011e"+
		"\u011f\u0003\u0006\u0003\u0000\u011f/\u0001\u0000\u0000\u0000\u0120\u0121"+
		"\u0005\u001b\u0000\u0000\u0121\u0122\u0003\u0006\u0003\u0000\u01221\u0001"+
		"\u0000\u0000\u0000\u0123\u0124\u0005\u001c\u0000\u0000\u0124\u0125\u0005"+
		"<\u0000\u0000\u01253\u0001\u0000\u0000\u0000\u0126\u0127\u0005\u001d\u0000"+
		"\u0000\u0127\u0128\u0005<\u0000\u0000\u01285\u0001\u0000\u0000\u0000\u0129"+
		"\u012a\u0005\u001e\u0000\u0000\u012a\u012b\u0005<\u0000\u0000\u012b7\u0001"+
		"\u0000\u0000\u0000\u012c\u012d\u0005\u001f\u0000\u0000\u012d\u0132\u0005"+
		"<\u0000\u0000\u012e\u012f\u0005<\u0000\u0000\u012f\u0131\u0005<\u0000"+
		"\u0000\u0130\u012e\u0001\u0000\u0000\u0000\u0131\u0134\u0001\u0000\u0000"+
		"\u0000\u0132\u0130\u0001\u0000\u0000\u0000\u0132\u0133\u0001\u0000\u0000"+
		"\u0000\u01339\u0001\u0000\u0000\u0000\u0134\u0132\u0001\u0000\u0000\u0000"+
		"\u0135\u0136\u0005 \u0000\u0000\u0136\u0137\u0005<\u0000\u0000\u0137\u0138"+
		"\u0005<\u0000\u0000\u0138;\u0001\u0000\u0000\u0000\u0139\u013a\u0005!"+
		"\u0000\u0000\u013a\u013b\u0005<\u0000\u0000\u013b\u013c\u0005<\u0000\u0000"+
		"\u013c=\u0001\u0000\u0000\u0000\u013d\u013e\u0005\"\u0000\u0000\u013e"+
		"\u013f\u0005<\u0000\u0000\u013f\u0140\u0005<\u0000\u0000\u0140?\u0001"+
		"\u0000\u0000\u0000\u0141\u0142\u0005#\u0000\u0000\u0142\u0143\u0005<\u0000"+
		"\u0000\u0143\u0144\u0005<\u0000\u0000\u0144A\u0001\u0000\u0000\u0000\u0145"+
		"\u0147\u0005$\u0000\u0000\u0146\u0148\u0005<\u0000\u0000\u0147\u0146\u0001"+
		"\u0000\u0000\u0000\u0147\u0148\u0001\u0000\u0000\u0000\u0148C\u0001\u0000"+
		"\u0000\u0000\u0149\u014b\u0005%\u0000\u0000\u014a\u014c\u0005<\u0000\u0000"+
		"\u014b\u014a\u0001\u0000\u0000\u0000\u014b\u014c\u0001\u0000\u0000\u0000"+
		"\u014cE\u0001\u0000\u0000\u0000\u014d\u014f\u0005&\u0000\u0000\u014e\u0150"+
		"\u0005<\u0000\u0000\u014f\u014e\u0001\u0000\u0000\u0000\u014f\u0150\u0001"+
		"\u0000\u0000\u0000\u0150\u0152\u0001\u0000\u0000\u0000\u0151\u0153\u0005"+
		"=\u0000\u0000\u0152\u0151\u0001\u0000\u0000\u0000\u0152\u0153\u0001\u0000"+
		"\u0000\u0000\u0153G\u0001\u0000\u0000\u0000\u0154\u0155\u0005\'\u0000"+
		"\u0000\u0155\u0156\u0005<\u0000\u0000\u0156\u0157\u0005<\u0000\u0000\u0157"+
		"I\u0001\u0000\u0000\u0000\u0158\u0159\u0005(\u0000\u0000\u0159\u015a\u0005"+
		"<\u0000\u0000\u015aK\u0001\u0000\u0000\u0000\u015b\u015c\u0005)\u0000"+
		"\u0000\u015c\u015d\u0005<\u0000\u0000\u015d\u015e\u0005<\u0000\u0000\u015e"+
		"\u015f\u0005<\u0000\u0000\u015fM\u0001\u0000\u0000\u0000\u0160\u0161\u0005"+
		"*\u0000\u0000\u0161\u0162\u0005<\u0000\u0000\u0162\u0163\u0005<\u0000"+
		"\u0000\u0163O\u0001\u0000\u0000\u0000\u0164\u0165\u0005+\u0000\u0000\u0165"+
		"\u0166\u0005<\u0000\u0000\u0166Q\u0001\u0000\u0000\u0000\u0167\u0168\u0005"+
		",\u0000\u0000\u0168\u0169\u0005<\u0000\u0000\u0169S\u0001\u0000\u0000"+
		"\u0000\u016a\u016b\u0005-\u0000\u0000\u016b\u016c\u0005<\u0000\u0000\u016c"+
		"U\u0001\u0000\u0000\u0000\u016d\u016e\u0005.\u0000\u0000\u016e\u016f\u0003"+
		"\u0006\u0003\u0000\u016fW\u0001\u0000\u0000\u0000\u0170\u0171\u0005/\u0000"+
		"\u0000\u0171\u0172\u0005=\u0000\u0000\u0172\u0176\u0005\u0002\u0000\u0000"+
		"\u0173\u0175\u0003\u0004\u0002\u0000\u0174\u0173\u0001\u0000\u0000\u0000"+
		"\u0175\u0178\u0001\u0000\u0000\u0000\u0176\u0174\u0001\u0000\u0000\u0000"+
		"\u0176\u0177\u0001\u0000\u0000\u0000\u0177\u0179\u0001\u0000\u0000\u0000"+
		"\u0178\u0176\u0001\u0000\u0000\u0000\u0179\u017a\u0005\u0003\u0000\u0000"+
		"\u017aY\u0001\u0000\u0000\u0000\u017b\u017c\u00050\u0000\u0000\u017c\u017d"+
		"\u0003\u0006\u0003\u0000\u017d[\u0001\u0000\u0000\u0000\u017e\u017f\u0005"+
		"1\u0000\u0000\u017f\u0180\u0003\u0006\u0003\u0000\u0180]\u0001\u0000\u0000"+
		"\u0000\u0181\u0182\u00052\u0000\u0000\u0182\u0183\u0005\u0015\u0000\u0000"+
		"\u0183\u0184\u0005<\u0000\u0000\u0184\u0185\u00053\u0000\u0000\u0185\u0186"+
		"\u0003\u001a\r\u0000\u0186_\u0001\u0000\u0000\u0000\u0187\u0188\u0005"+
		"2\u0000\u0000\u0188\u0189\u0005\u0016\u0000\u0000\u0189\u018a\u0005<\u0000"+
		"\u0000\u018a\u018b\u00053\u0000\u0000\u018b\u018c\u0003\u001a\r\u0000"+
		"\u018ca\u0001\u0000\u0000\u0000\u018d\u018e\u00052\u0000\u0000\u018e\u018f"+
		"\u0005\u0017\u0000\u0000\u018f\u0190\u0005<\u0000\u0000\u0190\u0191\u0005"+
		"3\u0000\u0000\u0191\u0192\u0003\u001a\r\u0000\u0192c\u0001\u0000\u0000"+
		"\u0000\u0193\u0194\u00052\u0000\u0000\u0194\u0195\u0005\u0018\u0000\u0000"+
		"\u0195\u0196\u0005<\u0000\u0000\u0196\u0197\u00053\u0000\u0000\u0197\u0198"+
		"\u0003\u001a\r\u0000\u0198e\u0001\u0000\u0000\u0000\u0199\u019a\u0005"+
		"2\u0000\u0000\u019a\u019b\u0005\u0019\u0000\u0000\u019b\u019c\u0005<\u0000"+
		"\u0000\u019c\u019d\u0005<\u0000\u0000\u019d\u019e\u0005<\u0000\u0000\u019e"+
		"\u019f\u00053\u0000\u0000\u019f\u01a0\u0003\u001a\r\u0000\u01a0g\u0001"+
		"\u0000\u0000\u0000\u000fin\u00a4\u00ac\u00ba\u00e0\u00e4\u00ee\u0100\u0132"+
		"\u0147\u014b\u014f\u0152\u0176";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}