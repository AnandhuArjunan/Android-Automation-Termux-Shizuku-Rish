package com.anandhu.shizuku.rish.automation.util;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class CommandExecutor {

    public static ProcessResult execute(String[] command) {
        System.out.println("Command to execute: " + String.join(" ", command) );

        StringBuilder stdout = new StringBuilder();
        StringBuilder stderr = new StringBuilder();
        try {
            Process process = Runtime.getRuntime().exec(command);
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
            return new ProcessResult(exitCode, stdout.toString().trim(), stderr.toString().trim()
            );
        } catch (Exception e) {
            System.out.println("Command Execution Error: " + e.getMessage());
            return new ProcessResult(-1, stdout.toString(), e.getMessage()
            );
        }
    }
}

