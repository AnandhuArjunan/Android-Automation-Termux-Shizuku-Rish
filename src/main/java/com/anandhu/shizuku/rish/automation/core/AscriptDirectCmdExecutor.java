package com.anandhu.shizuku.rish.automation.core;

public abstract class AscriptDirectCmdExecutor implements Executor {


    protected abstract String[] transformToAdb(Object ...aScriptArgs);

    @Override
    public Object execute(Object ...aScriptArgs){
         String[] adbCommand = transformToAdb(aScriptArgs);
         return AdbScriptExecutor.executeScript(adbCommand);
    }

}
