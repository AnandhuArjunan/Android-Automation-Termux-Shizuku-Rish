package com.anandhu.shizuku.rish.automation.scripts;
import com.anandhu.shizuku.rish.automation.core.AscriptDirectCmdExecutor;

public class WmDensityScript extends AscriptDirectCmdExecutor {
    @Override
    protected String[] transformToAdb(Object... aScriptArgs) {
        return new String[]{"wm","density",aScriptArgs[0].toString()};
    }
}
