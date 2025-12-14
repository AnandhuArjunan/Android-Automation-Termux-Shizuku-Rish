grammar Ascript;

// ---------------------------
// Entry Rule
// ---------------------------
script
    : statement* EOF
    ;

// ---------------------------
// Statements
// ---------------------------
statement
    : waitStmt
    | dumpUiStmt
    | clickByTextStmt
    | clickByPathStmt
    | openActivityStmt
    | swipeStmt
    | ifFoundTextStmt
    | ifFoundPathStmt
    | clickStmt
    | inputTextStmt               // INPUT "something"
    | inputKeyeventStmt           // <-- NEW: INPUT KEYEVENT STRING
    ;

// ---------------------------
// Single Commands
// ---------------------------

// WAIT or WAIT INT
waitStmt
    : 'WAIT' INT?
    ;

// DUMP_UI
dumpUiStmt
    : 'DUMP_UI'
    ;

// CLICK_BY_TEXT "something"
clickByTextStmt
    : 'CLICK_BY_TEXT' STRING
    ;

// CLICK_BY_PATH "something"
clickByPathStmt
    : 'CLICK_BY_PATH' STRING
    ;

// OPEN_ACTIVITY "pkg" "activity"
openActivityStmt
    : 'OPEN_ACTIVITY' STRING STRING
    ;

// SWIPE INT INT INT INT INT
swipeStmt
    : 'SWIPE' INT INT INT INT INT
    ;

// CLICK INT INT
clickStmt
    : 'CLICK' INT INT
    ;

// INPUT "something"
inputTextStmt
    : 'INPUT' STRING
    ;

// INPUT KEYEVENT "EVENT_NAME"
inputKeyeventStmt
    : 'INPUT' 'KEYEVENT' STRING
    ;

// ---------------------------
// IFFOUND structures
// ---------------------------

// IFFOUND CLICK_BY_TEXT "x" IFNOT SWIPE ...
ifFoundTextStmt
    : 'IFFOUND' 'CLICK_BY_TEXT' STRING 'IFNOT' swipeStmt
    ;

// IFFOUND CLICK_BY_PATH "x" IFNOT SWIPE ...
ifFoundPathStmt
    : 'IFFOUND' 'CLICK_BY_PATH' STRING 'IFNOT' swipeStmt
    ;

// ---------------------------
// Lexer Rules
// ---------------------------

// Simple quoted string rule
STRING
    : '"' (~["\r\n])* '"'
    ;

INT
    : [0-9]+
    ;

WS
    : [ \t\r\n]+ -> skip
    ;

COMMENT
    : '//' ~[\r\n]* -> skip
    ;
