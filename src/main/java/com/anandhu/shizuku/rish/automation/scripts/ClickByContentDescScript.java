package com.anandhu.shizuku.rish.automation.scripts;

import com.anandhu.shizuku.rish.automation.HierarchyBean;
import com.anandhu.shizuku.rish.automation.UiNode;
import com.anandhu.shizuku.rish.automation.core.Executor;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ClickByContentDescScript implements Executor {

    @Override
    public Object execute(Object... aScriptArgs) {
        String contentDesc = aScriptArgs[0].toString();
        if (contentDesc.startsWith("\"") && contentDesc.endsWith("\"")) {
            contentDesc = contentDesc.substring(1, contentDesc.length() - 1);
        }

        HierarchyBean hierarchy = new DumpUiScript().execute();
        if (hierarchy == null || hierarchy.getNode() == null) {
            System.out.println("CLICK_BY_CONTENT_DESC: No UI dump available");
            return false;
        }

        UiNode found = findNodeByContentDesc(hierarchy.getNode(), contentDesc);
        if (found == null) {
            System.out.println("CLICK_BY_CONTENT_DESC: Node not found for content-desc: " + contentDesc);
            return false;
        }

        String bounds = found.getBounds();
        if (bounds == null || bounds.isEmpty()) {
            System.out.println("CLICK_BY_CONTENT_DESC: No bounds for node");
            return false;
        }

        Pattern pattern = Pattern.compile("\\[(\\d+),(\\d+)\\]\\[(\\d+),(\\d+)\\]");
        Matcher matcher = pattern.matcher(bounds);
        if (matcher.find()) {
            int x1 = Integer.parseInt(matcher.group(1));
            int y1 = Integer.parseInt(matcher.group(2));
            int x2 = Integer.parseInt(matcher.group(3));
            int y2 = Integer.parseInt(matcher.group(4));
            int centerX = (x1 + x2) / 2;
            int centerY = (y1 + y2) / 2;
            System.out.println("CLICK_BY_CONTENT_DESC: Clicking at (" + centerX + ", " + centerY + ")");
            new ClickScript().execute(String.valueOf(centerX), String.valueOf(centerY));
            return true;
        }
        return false;
    }

    private UiNode findNodeByContentDesc(UiNode node, String contentDesc) {
        if (node == null) return null;
        if (contentDesc.equals(node.getContentDesc())) return node;
        List<UiNode> children = node.getChildren();
        if (children != null) {
            for (UiNode child : children) {
                UiNode found = findNodeByContentDesc(child, contentDesc);
                if (found != null) return found;
            }
        }
        return null;
    }
}
