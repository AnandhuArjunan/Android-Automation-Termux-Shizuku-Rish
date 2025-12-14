package com.anandhu.shizuku.rish.automation.experimental;

import com.anandhu.shizuku.rish.automation.HierarchyBean;
import com.anandhu.shizuku.rish.automation.UiNode;
import com.anandhu.shizuku.rish.automation.core.AdbScriptExecutor;
import com.anandhu.shizuku.rish.automation.scripts.ClickScript;
import com.anandhu.shizuku.rish.automation.scripts.DumpUiScript;
import com.anandhu.shizuku.rish.automation.scripts.InputKeyEventScript;
import com.anandhu.shizuku.rish.automation.scripts.InputScript;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.apache.commons.lang3.StringEscapeUtils;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class WhatsappAI {


    public static void main(String[] args) throws InterruptedException {

        DumpUiScript dumpUiScript = new DumpUiScript();
        String[] string = new String[]{"am","start","-a android.intent.action.VIEW","-d","https://wa.me/"+args[0]};
        AdbScriptExecutor.executeScript(string);
        delay(2000);

        while (true){
            WhatsappMsg latest = findTheLatestMessage((HierarchyBean) dumpUiScript.execute(null));
            System.out.println(latest);
            if(latest.category.equalsIgnoreCase("opponent")){
                String data = sendMessage(args,latest.message);
                System.out.println("COMMAND PRINT : "+data);
                new InputScript().execute(data);
                new InputKeyEventScript().execute("KEYCODE_BACK");
                new ClickScript().execute("997","2250");
            }else if(latest.category.equalsIgnoreCase("mine")){
                delay(1000);
            }
        }

    }

    public static void main2(String[] args) {
        Client client = new Client();
        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-2.5-flash",
                        "who are you ",
                        null);

        System.out.println(response.text());
    }

    private static String sendMessage(String[] args,String previousMessage) throws InterruptedException {

        String prePrmopt = "";
        if(args.length == 2){
            prePrmopt = args[1];
        }

        Client client = new Client();
        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-2.5-flash",
                        prePrmopt+previousMessage,
                        null);

        return response.text();

    }

    private static WhatsappMsg findTheLatestMessage(HierarchyBean hierarchyBean) {
        System.out.println(hierarchyBean);
        List<UiNode> uiNodes = new ArrayList<>();
        uiNodeFinder(hierarchyBean.getNode(),uiNodes,"com.whatsapp:id/message_text");
        System.out.println(uiNodes.size());
        UiNode latest = uiNodes.get(uiNodes.size()-1);
        String bounds = latest.getBounds();

        Pattern pattern = Pattern.compile("\\[(\\d+),");
        Matcher matcher = pattern.matcher(bounds);

        int numberInt = 0;
        if (matcher.find()) {
            String extractedNumber = matcher.group(1);
            System.out.println("Extracted number: " + extractedNumber); // Output: Extracted number: 44

             numberInt = Integer.parseInt(extractedNumber);
        } else {
            throw new RuntimeException("buhahaaaaaaa");
        }

        WhatsappMsg whatsappMsg = new WhatsappMsg(numberInt<50?"opponent":"mine",latest.getText());
        return whatsappMsg;
    }



    private static void uiNodeFinder(UiNode node, List<UiNode> uiNodes,String resourceId) {

        if(node == null){
            return;
        }
        if(resourceId.equalsIgnoreCase(node.getResourceId())){
            uiNodes.add(node);
        }

        if (null !=node.getChildren() ){
            node.getChildren().forEach(child -> uiNodeFinder(child,uiNodes,resourceId));

        }


    }

    private static void delay(int delay) throws InterruptedException {
        Thread.sleep(delay);
    }



    record WhatsappMsg(String category,String message){

    }


}
