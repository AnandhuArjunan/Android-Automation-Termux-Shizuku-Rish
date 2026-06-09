package com.anandhu.shizuku.rish.automation.scripts;
import com.anandhu.shizuku.rish.automation.core.AscriptDirectCmdExecutor;

public class ScreenshotScript extends AscriptDirectCmdExecutor {
    @Override
    protected String[] transformToAdb(Object... aScriptArgs) {
        String path = aScriptArgs.length > 0 ? aScriptArgs[0].toString() : "/sdcard/screenshot.png";
        return new String[]{"screencap","-p",path};
    }
}
