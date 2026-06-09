package com.anandhu.shizuku.rish.automation.scripts;
import com.anandhu.shizuku.rish.automation.core.AscriptDirectCmdExecutor;

public class StartServiceScript extends AscriptDirectCmdExecutor {
    @Override
    protected String[] transformToAdb(Object... aScriptArgs) {
        return new String[]{"am","startservice","-n",aScriptArgs[0].toString()+"/"+aScriptArgs[1].toString()};
    }
}
