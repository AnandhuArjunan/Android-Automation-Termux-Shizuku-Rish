package com.anandhu.shizuku.rish.automation.util;

import com.anandhu.shizuku.rish.automation.core.AdbScriptExecutor;
import org.apache.commons.lang3.StringUtils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class AdbUtils {



    public static String getCurrentActivity(){
        ProcessResult processResult = AdbScriptExecutor.execute(new String[]{ "dumpsys window | grep -E 'mCurrentFocus|mFocusedApp'"});
        while (true){
            if(StringUtils.isAllBlank(processResult.getStandardOutput())){
                processResult = AdbScriptExecutor.execute(new String[]{ "dumpsys window | grep -E 'mCurrentFocus|mFocusedApp'"});
            }else {
                break;
            }
        }
        Pattern pattern = Pattern.compile("u\\d+\\s+([^}]+)");
        Matcher matcher = pattern.matcher(processResult.getStandardOutput());
        return  matcher.find()?matcher.group(1).trim():"";
    }

}
