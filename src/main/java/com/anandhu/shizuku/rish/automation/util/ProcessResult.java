package com.anandhu.shizuku.rish.automation.util;
public class ProcessResult {
    private final int exitCode;
    private final String standardOutput;
    private final String standardError;

    public ProcessResult(int exitCode, String standardOutput, String standardError) {
        this.exitCode = exitCode;
        this.standardOutput = standardOutput;
        this.standardError = standardError;
    }

    public int getExitCode() {
        return exitCode;
    }

    public String getStandardOutput() {
        return standardOutput;
    }

    public String getStandardError() {
        return standardError;
    }

    @Override
    public String toString() {
        return "ProcessResult{" +
                "exitCode=" + exitCode +
                ", standardOutput='" + standardOutput + '\'' +
                ", standardError='" + standardError + '\'' +
                '}';
    }
}
