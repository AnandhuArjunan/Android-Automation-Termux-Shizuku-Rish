package com.anandhu.shizuku.rish.automation.scripts;
import com.anandhu.shizuku.rish.automation.core.AscriptDirectCmdExecutor;
import java.util.ArrayList;
import java.util.List;

public class BroadcastScript extends AscriptDirectCmdExecutor {
    @Override
    protected String[] transformToAdb(Object... aScriptArgs) {
        List<String> cmd = new ArrayList<>();
        cmd.add("am");
        cmd.add("broadcast");
        cmd.add("-a");
        cmd.add(aScriptArgs[0].toString());
        // Optional extras: pairs of key, value
        for (int i = 1; i + 1 < aScriptArgs.length; i += 2) {
            cmd.add("-e");
            cmd.add(aScriptArgs[i].toString());
            cmd.add(aScriptArgs[i + 1].toString());
        }
        return cmd.toArray(new String[0]);
    }
}
