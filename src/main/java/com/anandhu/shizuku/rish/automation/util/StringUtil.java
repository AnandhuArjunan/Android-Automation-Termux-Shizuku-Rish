package com.anandhu.shizuku.rish.automation.util;

public class StringUtil {
    public static String removeQuotes(String string){
        if (string == null) return null;
        if (string.length() >= 2 && string.startsWith("\"") && string.endsWith("\"")) {
            return string.substring(1, string.length() - 1);
        }
        return string;
    }

}
