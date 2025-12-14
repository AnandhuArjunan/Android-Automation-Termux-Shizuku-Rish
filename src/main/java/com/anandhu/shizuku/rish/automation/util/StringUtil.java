package com.anandhu.shizuku.rish.automation.util;

public class StringUtil {
    public static String removeQuotes(String string){
        return string.substring(1, string.length() - 1);
    }

}
