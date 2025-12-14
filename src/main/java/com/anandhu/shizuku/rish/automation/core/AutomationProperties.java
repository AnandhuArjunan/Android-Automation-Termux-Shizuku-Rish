package com.anandhu.shizuku.rish.automation.core;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Loads automation properties from a file named 'automation.properties'
 * located in the user's home directory.
 */
public class AutomationProperties {

    private static final Properties properties = new Properties();
    private static final String PROPERTIES_FILE_NAME = "automation.properties";

    static {
        String userHome = System.getProperty("user.home");
        File propertiesFile = new File(userHome, PROPERTIES_FILE_NAME);

        if (propertiesFile.exists()) {
            try (FileInputStream fis = new FileInputStream(propertiesFile)) {
                properties.load(fis);
            } catch (IOException e) {
                System.err.println("Error loading " + PROPERTIES_FILE_NAME + ": " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            System.err.println("Automation properties file not found at: " + propertiesFile.getAbsolutePath());
            System.err.println("Please create the file in your user home directory with the following content:");
        }
    }

    private AutomationProperties() {
        // private constructor to prevent instantiation
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    public static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

}
