package com.anandhu.shizuku.rish.automation.scripts;
import com.anandhu.shizuku.rish.automation.core.AscriptDirectCmdExecutor;

public class ListPackagesScript extends AscriptDirectCmdExecutor {
    @Override
    protected String[] transformToAdb(Object... aScriptArgs) {
        if (aScriptArgs.length > 0 && aScriptArgs[0] != null) {
            return new String[]{"pm","list","packages",aScriptArgs[0].toString()};
        }
        return new String[]{"pm","list","packages"};
    }
}
