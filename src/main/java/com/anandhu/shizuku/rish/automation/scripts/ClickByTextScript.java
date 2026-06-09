package com.anandhu.shizuku.rish.automation.scripts;

import com.anandhu.shizuku.rish.automation.HierarchyBean;
import com.anandhu.shizuku.rish.automation.UiNode;
import com.anandhu.shizuku.rish.automation.core.AutomationProperties;
import com.anandhu.shizuku.rish.automation.core.Executor;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ClickByTextScript implements Executor {



   /* @Override
    public Object execute(Object... aScriptArgs) {

        DumpUiScript dumpUiScript = new DumpUiScript();
        dumpUiScript.execute((Object) null);

        String raw = (String) aScriptArgs[0];
        String text = raw.substring(1, raw.length() - 1);
        String dumpFile = AutomationProperties.getProperty("ui.dump.xml.loc") + "/dump.xml";

        try {
            File inputFile = new File(dumpFile);
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(inputFile);
            doc.getDocumentElement().normalize();

            Node node = findNodeByText(doc.getDocumentElement(), text);

            if (node != null) {
                String bounds = node.getAttributes().getNamedItem("bounds").getNodeValue();
                // bounds is in format [x1,y1][x2,y2]
                Pattern p = Pattern.compile("\\[(\\d+),(\\d+)\\]\\[(\\d+),(\\d+)\\]");
                Matcher m = p.matcher(bounds);
                if (m.matches()) {
                    int x1 = Integer.parseInt(m.group(1));
                    int y1 = Integer.parseInt(m.group(2));
                    int x2 = Integer.parseInt(m.group(3));
                    int y2 = Integer.parseInt(m.group(4));

                    int centerX = (x1 + x2) / 2;
                    int centerY = (y1 + y2) / 2;
                    ClickScript clickScript = new ClickScript();
                    clickScript.execute(String.valueOf(centerX), String.valueOf(centerY));
                    return true;
                }
            } else {
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }*/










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


    @Override
    public Object execute(Object... aScriptArgs) {
        String raw = (String) aScriptArgs[0];
        String text = raw.substring(1, raw.length() - 1);
        DumpUiScript dumpUiScript = new DumpUiScript();
        long start = System.nanoTime();

        HierarchyBean hierarchyBean = dumpUiScript.execute();
        long t1 = System.nanoTime();
        System.out.println("doSomething: " + (t1 - start));

        String bounds = uiNodeFinder(hierarchyBean.getNode(), text);
        System.out.println("HI "+bounds+" DATA:"+text);
        if (bounds == null) {
            return false;
        } else {
            return clickAccordingToBounds(bounds);
        }
    }

    public boolean clickAccordingToBounds(String bounds) {
        Pattern p = Pattern.compile("\\[(\\d+),(\\d+)\\]\\[(\\d+),(\\d+)\\]");
        Matcher m = p.matcher(bounds);
        if (m.matches()) {
            int x1 = Integer.parseInt(m.group(1));
            int y1 = Integer.parseInt(m.group(2));
            int x2 = Integer.parseInt(m.group(3));
            int y2 = Integer.parseInt(m.group(4));

            int centerX = (x1 + x2) / 2;
            int centerY = (y1 + y2) / 2;
            ClickScript clickScript = new ClickScript();
            clickScript.execute(String.valueOf(centerX), String.valueOf(centerY));
            return true;
        }
        return false;
    }
}
