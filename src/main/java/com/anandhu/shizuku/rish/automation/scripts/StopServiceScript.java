package com.anandhu.shizuku.rish.automation.scripts;
import com.anandhu.shizuku.rish.automation.core.AscriptDirectCmdExecutor;

public class StopServiceScript extends AscriptDirectCmdExecutor {
    @Override
    protected String[] transformToAdb(Object... aScriptArgs) {
        return new String[]{"am","stopservice","-n",aScriptArgs[0].toString()+"/"+aScriptArgs[1].toString()};
    }
}
