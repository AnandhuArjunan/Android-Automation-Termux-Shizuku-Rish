package com.anandhu.shizuku.rish.automation.scripts;

import com.anandhu.shizuku.rish.automation.HierarchyBean;
import com.anandhu.shizuku.rish.automation.UiNode;
import com.anandhu.shizuku.rish.automation.core.Executor;
import com.anandhu.shizuku.rish.automation.util.StringUtil;

import java.util.List;

public class ClickFromGroupScript implements Executor {
    @Override
    public Object execute(Object... aScriptArgs) {
        String groupResourceId = StringUtil.removeQuotes((String) aScriptArgs[0]);
        String groupIdentityFromText = StringUtil.removeQuotes((String) aScriptArgs[1]);
        String textToClick = StringUtil.removeQuotes((String) aScriptArgs[2]);
        DumpUiScript dumpUiScript = new DumpUiScript();
        HierarchyBean hierarchyBean = dumpUiScript.execute();
        List<UiNode> identified = new java.util.ArrayList<UiNode>();
        uiNodeFinderByResource(identified, hierarchyBean.getNode(), groupResourceId);
        for (UiNode uiNode : identified) {
            if(uiNodeFinder(uiNode, groupIdentityFromText) != null) {
               String bounds = uiNodeFinder(uiNode, textToClick);
               if (bounds != null) {
                   return new ClickByTextScript().clickAccordingToBounds(bounds);
               }else {
                   return false;
               }

            }
        }
        return false;
    }


    private static void uiNodeFinderByResource(List<UiNode> identified, UiNode node, String resourceId) {
        if(node == null){
            return ;
        }
        if(resourceId.equalsIgnoreCase(node.getResourceId())){
             identified.add(node);
        }
        if (null !=node.getChildren() ){

            for(UiNode uiNode : node.getChildren()){
                uiNodeFinderByResource(identified,uiNode,resourceId);

            }

        }
    }

    private static String uiNodeFinder(UiNode node, String text) {

        if(node == null){
            return null;
        }
        if(text.equalsIgnoreCase(node.getText())){
            return node.getBounds();
        }
        if (null !=node.getChildren() ){

            for(UiNode uiNode : node.getChildren()){
                String found = uiNodeFinder(uiNode,text);
                if(null != found){
                    return found;
                }
            }

        }
        return null;

    }

}
