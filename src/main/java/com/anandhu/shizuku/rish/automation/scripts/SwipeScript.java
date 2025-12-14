package com.anandhu.shizuku.rish.automation.scripts;

import com.anandhu.shizuku.rish.automation.core.AscriptDirectCmdExecutor;

import java.util.Optional;

public class SwipeScript extends AscriptDirectCmdExecutor {


    @Override
    protected String[] transformToAdb(Object... aScriptArgs) {
        return new String[]{"input","swipe",(String) aScriptArgs[0],(String) aScriptArgs[1],
                (String) aScriptArgs[2],(String) aScriptArgs[3],(String) aScriptArgs[4]};
    }
}
