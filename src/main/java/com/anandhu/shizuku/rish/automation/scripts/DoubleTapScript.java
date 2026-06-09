package com.anandhu.shizuku.rish.automation.scripts;
import com.anandhu.shizuku.rish.automation.core.AscriptDirectCmdExecutor;

public class DoubleTapScript extends AscriptDirectCmdExecutor {
    @Override
    protected String[] transformToAdb(Object... aScriptArgs) {
        // First tap - second tap done from visitor with a tiny delay
        return new String[]{"input","tap",aScriptArgs[0].toString(),aScriptArgs[1].toString()};
    }
}
