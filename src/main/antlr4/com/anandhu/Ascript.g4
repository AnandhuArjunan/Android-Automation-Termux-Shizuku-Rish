grammar Ascript;

// ---------------------------
// Entry Rule
// ---------------------------
script
    : header? statement* EOF
    ;

// ---------------------------
// Optional Header
// ---------------------------
header
    : 'STOP_ON_FAIL' BOOLEAN
    ;

// ---------------------------
// Statements
// ---------------------------
statement
    : waitStmt
    | dumpUiStmt
    | clickByTextStmt
    | clickByPathStmt
    | clickByResourceIdStmt
    | clickByContentDescStmt
    | clickFromGroupStmt
    | openActivityStmt
    | swipeStmt
    | clickStmt
    | longPressStmt
    | doubleTapStmt
    | inputTextStmt
    | inputKeyeventStmt
    | screenshotStmt
    | screenRecordStmt
    | broadcastStmt
    | startServiceStmt
    | stopServiceStmt
    | forceStopStmt
    | clearDataStmt
    | installApkStmt
    | uninstallStmt
    | grantPermissionStmt
    | revokePermissionStmt
    | listPackagesStmt
    | dumpsysStmt
    | setPropStmt
    | getPropStmt
    | settingsPutStmt
    | settingsGetStmt
    | wmSizeStmt
    | wmDensityStmt
    | shellStmt
    | pinchStmt
    | ifFoundTextStmt
    | ifFoundPathStmt
    | ifFoundResourceIdStmt
    | ifFoundContentDescStmt
    | ifFoundClickFromGroupStmt
    | repeatStmt
    | logStmt
    | assertFoundTextStmt
    | setVarStmt
    | ifStmt
    | whileStmt
    ;

// ---------------------------
// Value (literal or variable reference)
// ---------------------------
value
    : STRING
    | INT
    | VARREF
    ;

// ---------------------------
// Block (group of statements)
// ---------------------------
block
    : '{' statement* '}'
    ;

// ---------------------------
// Variables
// ---------------------------

// SET $name "value" or SET $name 42 or SET $name $other
setVarStmt
    : 'SET' VARREF value
    ;

// ---------------------------
// IF / ELSE Conditional
// ---------------------------

// IF condition { ... } ELSE { ... }
ifStmt
    : 'IF' condition block ('ELSE' block)?
    ;

// ---------------------------
// WHILE Loop
// ---------------------------

// WHILE condition { ... }
whileStmt
    : 'WHILE' condition block
    ;

// ---------------------------
// Conditions
// ---------------------------
condition
    : 'FOUND_TEXT' value                    # foundTextCond
    | 'FOUND_RESOURCE_ID' value             # foundResIdCond
    | 'FOUND_CONTENT_DESC' value            # foundContentDescCond
    | 'NOT' condition                       # notCond
    | value EQ value                        # equalsCond
    | value NEQ value                       # notEqualsCond
    | value LT value                        # lessThanCond
    | value GT value                        # greaterThanCond
    | value LTE value                       # lessEqualCond
    | value GTE value                       # greaterEqualCond
    ;

// ---------------------------
// Input Simulation Commands
// ---------------------------

// WAIT or WAIT 5000 or WAIT $delay
waitStmt
    : 'WAIT' value?
    ;

// CLICK x y
clickStmt
    : 'CLICK' INT INT
    ;

// LONG_PRESS x y [duration]
longPressStmt
    : 'LONG_PRESS' INT INT INT?
    ;

// DOUBLE_TAP x y
doubleTapStmt
    : 'DOUBLE_TAP' INT INT
    ;

// SWIPE x1 y1 x2 y2 duration
swipeStmt
    : 'SWIPE' INT INT INT INT INT
    ;

// PINCH cx cy IN|OUT [offset]
pinchStmt
    : 'PINCH' INT INT STRING INT?
    ;

// INPUT "text" or INPUT $var
inputTextStmt
    : 'INPUT' value
    ;

// INPUT KEYEVENT "KEYCODE_XXX"
inputKeyeventStmt
    : 'INPUT' 'KEYEVENT' STRING
    ;

// ---------------------------
// UI Inspection Commands
// ---------------------------

// DUMP_UI
dumpUiStmt
    : 'DUMP_UI'
    ;

// CLICK_BY_TEXT "text" or CLICK_BY_TEXT $var
clickByTextStmt
    : 'CLICK_BY_TEXT' value
    ;

// CLICK_BY_PATH "path" or CLICK_BY_PATH $var
clickByPathStmt
    : 'CLICK_BY_PATH' value
    ;

// CLICK_BY_RESOURCE_ID "id" or CLICK_BY_RESOURCE_ID $var
clickByResourceIdStmt
    : 'CLICK_BY_RESOURCE_ID' value
    ;

// CLICK_BY_CONTENT_DESC "desc" or CLICK_BY_CONTENT_DESC $var
clickByContentDescStmt
    : 'CLICK_BY_CONTENT_DESC' value
    ;

// CLICK_FROM_GROUP "resourceId" "groupText" "textToClick"
clickFromGroupStmt
    : 'CLICK_FROM_GROUP' STRING STRING STRING
    ;

// ---------------------------
// Activity & App Management
// ---------------------------

// OPEN_ACTIVITY "package" "activity" or with $vars
openActivityStmt
    : 'OPEN_ACTIVITY' value value
    ;

// FORCE_STOP "package" or FORCE_STOP $var
forceStopStmt
    : 'FORCE_STOP' value
    ;

// CLEAR_DATA "package"
clearDataStmt
    : 'CLEAR_DATA' STRING
    ;

// INSTALL_APK "path/to/apk"
installApkStmt
    : 'INSTALL_APK' STRING
    ;

// UNINSTALL "package"
uninstallStmt
    : 'UNINSTALL' STRING
    ;

// ---------------------------
// Service & Broadcast
// ---------------------------

// BROADCAST "action" ["key1" "val1" "key2" "val2" ...]
broadcastStmt
    : 'BROADCAST' STRING (STRING STRING)*
    ;

// START_SERVICE "package" "service"
startServiceStmt
    : 'START_SERVICE' STRING STRING
    ;

// STOP_SERVICE "package" "service"
stopServiceStmt
    : 'STOP_SERVICE' STRING STRING
    ;

// ---------------------------
// Permissions
// ---------------------------

// GRANT_PERMISSION "package" "permission"
grantPermissionStmt
    : 'GRANT_PERMISSION' STRING STRING
    ;

// REVOKE_PERMISSION "package" "permission"
revokePermissionStmt
    : 'REVOKE_PERMISSION' STRING STRING
    ;

// ---------------------------
// Package Management
// ---------------------------

// LIST_PACKAGES or LIST_PACKAGES "-3"
listPackagesStmt
    : 'LIST_PACKAGES' STRING?
    ;

// ---------------------------
// Screen Capture
// ---------------------------

// SCREENSHOT or SCREENSHOT "/sdcard/shot.png"
screenshotStmt
    : 'SCREENSHOT' STRING?
    ;

// SCREEN_RECORD "/path/video.mp4" or SCREEN_RECORD "/path" 30
screenRecordStmt
    : 'SCREEN_RECORD' STRING? INT?
    ;

// ---------------------------
// System Properties & Settings
// ---------------------------

// SET_PROP "key" "value"
setPropStmt
    : 'SET_PROP' STRING STRING
    ;

// GET_PROP "key"
getPropStmt
    : 'GET_PROP' STRING
    ;

// SETTINGS_PUT "namespace" "key" "value"
settingsPutStmt
    : 'SETTINGS_PUT' STRING STRING STRING
    ;

// SETTINGS_GET "namespace" "key"
settingsGetStmt
    : 'SETTINGS_GET' STRING STRING
    ;

// ---------------------------
// Display Management
// ---------------------------

// WM_SIZE "1080x1920" or WM_SIZE "reset"
wmSizeStmt
    : 'WM_SIZE' STRING
    ;

// WM_DENSITY "480" or WM_DENSITY "reset"
wmDensityStmt
    : 'WM_DENSITY' STRING
    ;

// ---------------------------
// System Info
// ---------------------------

// DUMPSYS "service_name"
dumpsysStmt
    : 'DUMPSYS' STRING
    ;

// ---------------------------
// Raw Shell
// ---------------------------

// SHELL "any raw command here" or SHELL $var
shellStmt
    : 'SHELL' value
    ;

// ---------------------------
// Control Flow
// ---------------------------

// REPEAT 5 { ... }
repeatStmt
    : 'REPEAT' INT '{' statement* '}'
    ;

// ---------------------------
// Logging & Assertions
// ---------------------------

// LOG "message" or LOG $var
logStmt
    : 'LOG' value
    ;

// ASSERT_FOUND_TEXT "text" or ASSERT_FOUND_TEXT $var
assertFoundTextStmt
    : 'ASSERT_FOUND_TEXT' value
    ;

// ---------------------------
// IFFOUND Structures (scroll-search)
// ---------------------------

// IFFOUND CLICK_BY_TEXT "x" IFNOT SWIPE ...
ifFoundTextStmt
    : 'IFFOUND' 'CLICK_BY_TEXT' STRING 'IFNOT' swipeStmt
    ;

// IFFOUND CLICK_BY_PATH "x" IFNOT SWIPE ...
ifFoundPathStmt
    : 'IFFOUND' 'CLICK_BY_PATH' STRING 'IFNOT' swipeStmt
    ;

// IFFOUND CLICK_BY_RESOURCE_ID "x" IFNOT SWIPE ...
ifFoundResourceIdStmt
    : 'IFFOUND' 'CLICK_BY_RESOURCE_ID' STRING 'IFNOT' swipeStmt
    ;

// IFFOUND CLICK_BY_CONTENT_DESC "x" IFNOT SWIPE ...
ifFoundContentDescStmt
    : 'IFFOUND' 'CLICK_BY_CONTENT_DESC' STRING 'IFNOT' swipeStmt
    ;

// IFFOUND CLICK_FROM_GROUP "a" "b" "c" IFNOT SWIPE ...
ifFoundClickFromGroupStmt
    : 'IFFOUND' 'CLICK_FROM_GROUP' STRING STRING STRING 'IFNOT' swipeStmt
    ;

// ---------------------------
// Lexer Rules
// ---------------------------

BOOLEAN
    : 'TRUE' | 'FALSE'
    ;

// Comparison operators (multi-char before single-char for correct matching)
EQ  : '==' ;
NEQ : '!=' ;
LTE : '<=' ;
GTE : '>=' ;
LT  : '<' ;
GT  : '>' ;

// Variable reference: $varName
VARREF
    : '$' [a-zA-Z_] [a-zA-Z_0-9]*
    ;

STRING
    : '"' (~["\\\r\n] | '\\' .)* '"'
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

BLOCK_COMMENT
    : '/*' .*? '*/' -> skip
    ;
