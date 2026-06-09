package com.anandhu.shizuku.rish.automation.scripts;

import com.anandhu.shizuku.rish.automation.HierarchyBean;
import com.anandhu.shizuku.rish.automation.UiNode;
import com.anandhu.shizuku.rish.automation.core.Executor;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ClickByResourceIdScript implements Executor {

    @Override
    public Object execute(Object... aScriptArgs) {
        String resourceId = aScriptArgs[0].toString();
        // Remove quotes if present
        if (resourceId.startsWith("\"") && resourceId.endsWith("\"")) {
            resourceId = resourceId.substring(1, resourceId.length() - 1);
        }

        HierarchyBean hierarchy = new DumpUiScript().execute();
        if (hierarchy == null || hierarchy.getNode() == null) {
            System.out.println("CLICK_BY_RESOURCE_ID: No UI dump available");
            return false;
        }

        UiNode found = findNodeByResourceId(hierarchy.getNode(), resourceId);
        if (found == null) {
            System.out.println("CLICK_BY_RESOURCE_ID: Node not found for resource-id: " + resourceId);
            return false;
        }

        String bounds = found.getBounds();
        if (bounds == null || bounds.isEmpty()) {
            System.out.println("CLICK_BY_RESOURCE_ID: No bounds for node: " + resourceId);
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
            System.out.println("CLICK_BY_RESOURCE_ID: Clicking " + resourceId + " at (" + centerX + ", " + centerY + ")");
            new ClickScript().execute(String.valueOf(centerX), String.valueOf(centerY));
            return true;
        }

        System.out.println("CLICK_BY_RESOURCE_ID: Could not parse bounds: " + bounds);
        return false;
    }

    private UiNode findNodeByResourceId(UiNode node, String resourceId) {
        if (node == null) return null;
        if (resourceId.equals(node.getResourceId())) return node;
        List<UiNode> children = node.getChildren();
        if (children != null) {
            for (UiNode child : children) {
                UiNode found = findNodeByResourceId(child, resourceId);
                if (found != null) return found;
            }
        }
        return null;
    }
}
