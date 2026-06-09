package com.anandhu.shizuku.rish.automation.scripts;
import com.anandhu.shizuku.rish.automation.core.AscriptDirectCmdExecutor;

public class PinchScript extends AscriptDirectCmdExecutor {
    @Override
    protected String[] transformToAdb(Object... aScriptArgs) {
        // Pinch in/out at center: swipe from/to edges
        String cx = aScriptArgs[0].toString();
        String cy = aScriptArgs[1].toString();
        String direction = aScriptArgs[2].toString(); // IN or OUT
        String offset = aScriptArgs.length > 3 ? aScriptArgs[3].toString() : "200";
        int centerX = Integer.parseInt(cx);
        int centerY = Integer.parseInt(cy);
        int off = Integer.parseInt(offset);
        if ("IN".equalsIgnoreCase(direction)) {
            // Swipe from edges toward center
            return new String[]{"input","swipe",String.valueOf(centerX - off),String.valueOf(centerY),cx,cy,"300"};
        } else {
            // Swipe from center toward edges
            return new String[]{"input","swipe",cx,cy,String.valueOf(centerX + off),String.valueOf(centerY),"300"};
        }
    }
}
