package com.anandhu.shizuku.rish.automation.util;

import com.anandhu.shizuku.rish.automation.HierarchyBean;
import com.anandhu.shizuku.rish.automation.core.AutomationProperties;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;
import java.io.File;

public class DumpUtils {



    public static HierarchyBean getDump(){
        HierarchyBean hierarchyBean = null;
        try {
            JAXBContext jaxbContext = JAXBContext.newInstance(HierarchyBean.class);
            Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
            File xmlFile = new File(AutomationProperties.getProperty("ui.dump.xml.loc")+"/dump.xml");
            hierarchyBean = (HierarchyBean) unmarshaller.unmarshal(xmlFile);
            return hierarchyBean;

        } catch (JAXBException e) {
            return null;
        }
    }

}
