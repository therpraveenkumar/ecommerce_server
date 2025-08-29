package com.ecommerce.util.loadproperty;

import com.as.ecommerce.logging.LoggerHandler;
import com.ecommerce.util.SystemPropertyHandler;

import java.io.File;
import java.io.FileInputStream;
import java.util.HashMap;
import java.util.Properties;
import java.util.logging.Logger;

public class PropertyLoader {
    private static HashMap<String,String> settingsProp = new HashMap<>();
    private static HashMap<String,String> classProp = new HashMap<>();

    private static final Logger LOGGER = LoggerHandler.getECommerceLogger();

    static{
        String serverHome = SystemPropertyHandler.getServerHome();
        String settingsPropFilePath = serverHome + File.separator + "conf" + File.separator + "settings.properties";
        String classPropFilePath = serverHome + File.separator + "conf" + File.separator + "productClass.properties";

        settingsProp = loadProperty(settingsPropFilePath);
        classProp = loadProperty(classPropFilePath);
    }

    public static HashMap<String, String> loadProperty(String propFilePath) {
        HashMap<String,String> classMap = new HashMap<>();
        try {
            File file = new File(propFilePath);
            if(file.exists()) {
                Properties properties = new Properties();
                try (FileInputStream inputStream = new FileInputStream(file)) {
                    properties.load(inputStream);
                }
                for (String key : properties.stringPropertyNames()) {
                    String value = properties.getProperty(key);
                    if (value != null && !value.trim().isEmpty()) {
                        classMap.put(key, value.trim());
                    } else {
                        LOGGER.warning("Empty value found for key: " + key + ". This may cause issues in product class loading.");
                    }
                }
            } else {
                LOGGER.info("Property file not found at: " + propFilePath);
            }
        } catch (Exception e) {
            LOGGER.severe("Failed to load product class properties " + e);
        }
        return classMap;
    }

    public static String getProperty(String key) {
        if (key == null || key.isEmpty()) {
            LOGGER.warning("Key is null or empty. Cannot retrieve property.");
            return null;
        }

        if( settingsProp.containsKey(key)) {
            return settingsProp.get(key);
        } else if (classProp.containsKey(key)) {
            return classProp.get(key);
        } else {
            LOGGER.warning("Property not found for key: " + key);
            return null;
        }
    }
}
