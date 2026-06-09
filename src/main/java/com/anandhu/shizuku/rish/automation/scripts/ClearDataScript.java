package com.anandhu.shizuku.rish.automation.scripts;
import com.anandhu.shizuku.rish.automation.core.AscriptDirectCmdExecutor;

public class ClearDataScript extends AscriptDirectCmdExecutor {
    @Override
    protected String[] transformToAdb(Object... aScriptArgs) {
        return new String[]{"pm","clear",aScriptArgs[0].toString()};
    }
}
