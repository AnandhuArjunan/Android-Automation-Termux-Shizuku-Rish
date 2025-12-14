package com.anandhu.shizuku.rish.automation.scripts;

import com.anandhu.shizuku.rish.automation.core.AscriptDirectCmdExecutor;

public class OpenActivityScript extends AscriptDirectCmdExecutor {

    @Override
    protected String[] transformToAdb(Object... aScriptArgs) {
        return new String[]{"am", "start", "-n", aScriptArgs[0] + "/" + aScriptArgs[1]};
    }
}
