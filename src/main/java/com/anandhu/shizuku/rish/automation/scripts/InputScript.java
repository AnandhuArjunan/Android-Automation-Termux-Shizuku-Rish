package com.anandhu.shizuku.rish.automation.scripts;

import com.anandhu.shizuku.rish.automation.core.AscriptDirectCmdExecutor;

public class InputScript extends AscriptDirectCmdExecutor {
    @Override
    protected String[] transformToAdb(Object... aScriptArgs) {
        return new String[]{"input", "text", "\""+(String) aScriptArgs[0]+"\""};
    }
}
