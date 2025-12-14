package com.anandhu.shizuku.rish.automation.scripts;

import com.anandhu.shizuku.rish.automation.core.AscriptDirectCmdExecutor;

public class InputKeyEventScript extends AscriptDirectCmdExecutor {
    @Override
    protected String[] transformToAdb(Object... aScriptArgs) {
        return new String[]{"input", "keyevent", (String) aScriptArgs[0]};
    }
}
