package com.anandhu.shizuku.rish.automation.core;

/**
 * Represents the result of executing an Ascript statement.
 * Used by the visitor to track success/failure and support STOP_ON_FAIL.
 */
public enum ExecutionContext {
    SUCCESS, FAIL;

    /**
     * Converts a boolean status to an ExecutionContext.
     * @param status true for SUCCESS, false for FAIL
     * @return the corresponding ExecutionContext
     */
    public static ExecutionContext status(boolean status) {
        return status ? SUCCESS : FAIL;
    }
}
