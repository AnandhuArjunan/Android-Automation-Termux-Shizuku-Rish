package com.anandhu.shizuku.rish.automation.scripts;
import com.anandhu.shizuku.rish.automation.core.AscriptDirectCmdExecutor;

public class LongPressScript extends AscriptDirectCmdExecutor {
    @Override
    protected String[] transformToAdb(Object... aScriptArgs) {
        String x = aScriptArgs[0].toString();
        String y = aScriptArgs[1].toString();
        String duration = aScriptArgs.length > 2 ? aScriptArgs[2].toString() : "1500";
        return new String[]{"input","swipe",x,y,x,y,duration};
    }
}
