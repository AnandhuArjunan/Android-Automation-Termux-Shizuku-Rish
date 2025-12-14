package com.anandhu.shizuku.rish.automation.scripts;

import com.anandhu.shizuku.rish.automation.core.AscriptDirectCmdExecutor;

public class ClickScript extends AscriptDirectCmdExecutor {

    @Override
   protected String[] transformToAdb(Object... aScriptArgs) {
        return new String[]{"input","tap",(String) aScriptArgs[0],(String)aScriptArgs[1]};
    }
}
