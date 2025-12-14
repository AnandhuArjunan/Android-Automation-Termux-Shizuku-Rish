package com.anandhu.shizuku.rish.automation.scripts;

import com.anandhu.shizuku.rish.automation.HierarchyBean;
import com.anandhu.shizuku.rish.automation.UiNode;
import com.anandhu.shizuku.rish.automation.core.AdbScriptExecutor;
import com.anandhu.shizuku.rish.automation.core.AscriptDirectCmdExecutor;
import com.anandhu.shizuku.rish.automation.core.AutomationProperties;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
public class DumpUiScript extends AscriptDirectCmdExecutor {

    private static final JAXBContext context;

    static {
        try {
            context = JAXBContext.newInstance(HierarchyBean.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize JAXB Context", e);
        }
    }

    @Override
    protected String[] transformToAdb(Object... aScriptArgs) {
        return new String[]{"uiautomator", "dump", AutomationProperties.getProperty("ui.dump.xml.loc")+"/dump.xml"};
    }


    @Override
    public Object execute(Object... aScriptArgs) {

        super.execute(aScriptArgs);
        HierarchyBean hierarchyBean = null;
        try {
            Unmarshaller unmarshaller = context.createUnmarshaller();
            File xmlFile = new File(AutomationProperties.getProperty("ui.dump.xml.loc")+"/dump.xml");
            hierarchyBean = (HierarchyBean) unmarshaller.unmarshal(xmlFile);
            return hierarchyBean;

        } catch (JAXBException e) {
            return null;
        }
    }

    public HierarchyBean execute() {
        return (HierarchyBean) execute(null);
    }

}
