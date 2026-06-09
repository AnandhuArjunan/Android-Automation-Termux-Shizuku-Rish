package com.anandhu.shizuku.rish.automation.scripts;
import com.anandhu.shizuku.rish.automation.core.AscriptDirectCmdExecutor;

public class SettingsPutScript extends AscriptDirectCmdExecutor {
    @Override
    protected String[] transformToAdb(Object... aScriptArgs) {
        return new String[]{"settings","put",aScriptArgs[0].toString(),aScriptArgs[1].toString(),aScriptArgs[2].toString()};
    }
}
