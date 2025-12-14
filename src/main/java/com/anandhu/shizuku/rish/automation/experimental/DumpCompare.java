package com.anandhu.shizuku.rish.automation.experimental;

import com.anandhu.shizuku.rish.automation.HierarchyBean;
import com.anandhu.shizuku.rish.automation.UiNode;
import com.anandhu.shizuku.rish.automation.core.AutomationProperties;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;
import java.io.File;

public class DumpCompare {


    public static void main1(String[] args) {

        HierarchyBean hierarchyBean1 = null;
        HierarchyBean hierarchyBean2 = null;

        try {
            JAXBContext jaxbContext = JAXBContext.newInstance(HierarchyBean.class);
            Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
            File xmlFile1 = new File("whatsapp.xml");
            hierarchyBean1 = (HierarchyBean) unmarshaller.unmarshal(xmlFile1);

            File xmlFile2 = new File("whatsapp_2.xml");
            hierarchyBean2 = (HierarchyBean) unmarshaller.unmarshal(xmlFile2);

            System.out.println(hierarchyBean1.equals(hierarchyBean2));

        } catch (JAXBException e) {
        }


    }

    public static void main(String[] args) throws JAXBException {
        JAXBContext jaxbContext = JAXBContext.newInstance(HierarchyBean.class);
        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
        File xmlFile1 = new File("whatsapp.xml");
        HierarchyBean hierarchyBean1 = (HierarchyBean) unmarshaller.unmarshal(xmlFile1);
        System.out.println(uiNodeFinder(hierarchyBean1.getNode(),"Amf okay"));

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
