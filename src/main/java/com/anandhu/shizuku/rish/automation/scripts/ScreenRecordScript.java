package com.anandhu.shizuku.rish.automation.scripts;
import com.anandhu.shizuku.rish.automation.core.AscriptDirectCmdExecutor;

public class ScreenRecordScript extends AscriptDirectCmdExecutor {
    @Override
    protected String[] transformToAdb(Object... aScriptArgs) {
        String path = aScriptArgs.length > 0 ? aScriptArgs[0].toString() : "/sdcard/recording.mp4";
        if (aScriptArgs.length > 1) {
            return new String[]{"screenrecord","--time-limit",aScriptArgs[1].toString(),path};
        }
        return new String[]{"screenrecord",path};
    }
}
