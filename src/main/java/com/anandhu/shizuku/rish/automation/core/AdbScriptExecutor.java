package com.anandhu.shizuku.rish.automation.core;

import com.anandhu.shizuku.rish.automation.scripts.InputScript;
import com.anandhu.shizuku.rish.automation.util.ProcessResult;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class AdbScriptExecutor {


    public static void main(String[] args) {
        new InputScript().execute("sfishifh shighishigh");
    }

    public static boolean executeScript(String[] command){
        if (command == null || command.length == 0) {
            System.err.println("Command cannot be null or empty.");
            return false;
        }
        String prefix = AutomationProperties.getProperty("rish.adb.path");
        String commandString = String.join(" ", command);
        String commandWithAbsPath = "/system/bin/"+commandString;
        String finalCommand = prefix + " " +commandWithAbsPath;
        System.out.println("Executing command: " + finalCommand);
        try {
            Runtime runtime = Runtime.getRuntime();
            Process process = runtime.exec(finalCommand);
            BufferedReader stdInput = new BufferedReader(new InputStreamReader(process.getInputStream()));
            BufferedReader stdError = new BufferedReader(new InputStreamReader(process.getErrorStream()));
            String s;
            System.out.println("Standard output:");
            while ((s = stdInput.readLine()) != null) {
                System.out.println(s);
            }
            System.out.println("Standard error (if any):");
            while ((s = stdError.readLine()) != null) {
                System.out.println(s);
                return false;
            }
            int exitCode = process.waitFor();
            System.out.println("Process exited with code: " + exitCode);
            return true;

        } catch (IOException e) {
            System.out.println("An I/O error occurred while executing the command.");
            return false;

        } catch (InterruptedException e) {
            System.out.println("The command execution was interrupted.");
            Thread.currentThread().interrupt();
            return false;
        }
    }

    public static ProcessResult execute(String[] command){
        if (command == null || command.length == 0) {
            System.err.println("Command cannot be null or empty.");
            return new ProcessResult(-1, "", "Command cannot be null or empty.");
        }
        String prefix = AutomationProperties.getProperty("rish.adb.path");
        if(prefix == null) prefix = "";
        String commandString = String.join(" ", command);
        String commandWithAbsPath = "/system/bin/"+commandString;
        String finalCommand = prefix + (prefix.isEmpty() ? "" : " ") + commandWithAbsPath;
        System.out.println("Executing command: " + finalCommand);
        
        StringBuilder stdout = new StringBuilder();
        StringBuilder stderr = new StringBuilder();
        try {
            Runtime runtime = Runtime.getRuntime();
            Process process = runtime.exec(finalCommand);
            try (
                BufferedReader out = new BufferedReader(new InputStreamReader(process.getInputStream()));
                BufferedReader err = new BufferedReader(new InputStreamReader(process.getErrorStream()))
            ) {
                String line;
                while ((line = out.readLine()) != null) {
                    stdout.append(line).append('\n');
                }
                while ((line = err.readLine()) != null) {
                    stderr.append(line).append('\n');
                }
            }
            int exitCode = process.waitFor();
            return new ProcessResult(exitCode, stdout.toString().trim(), stderr.toString().trim());
        } catch (Exception e) {
            System.out.println("Command Execution Error: " + e.getMessage());
            return new ProcessResult(-1, stdout.toString(), e.getMessage());
        }
    }

}
