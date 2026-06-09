package com.anandhu.shizuku.rish.automation.scripts;
import com.anandhu.shizuku.rish.automation.core.AscriptDirectCmdExecutor;
import java.util.ArrayList;
import java.util.List;

public class ShellScript extends AscriptDirectCmdExecutor {
    @Override
    protected String[] transformToAdb(Object... aScriptArgs) {
        List<String> cmd = new ArrayList<>();
        for (Object arg : aScriptArgs) {
            cmd.add(arg.toString());
        }
        return cmd.toArray(new String[0]);
    }
}
