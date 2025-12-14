package com.anandhu.shizuku.rish.automation.core;

import com.anandhu.shizuku.rish.automation.scripts.InputScript;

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


}
