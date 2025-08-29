package com.ecommerce.util;

import com.as.ecommerce.logging.LoggerHandler;
import com.ecommerce.util.loadproperty.ProductLoaderConstant;
import com.ecommerce.util.loadproperty.PropertyLoader;

import java.util.logging.Logger;

public class ApiClassFactoryProvider {

    private static final Logger LOGGER = LoggerHandler.getECommerceLogger();

    private static FileAccessAPI fileAccessAPI = null;

    public static FileAccessAPI getFileAccessAPI() {
       if(fileAccessAPI == null) {
           fileAccessAPI = (FileAccessAPI) getImplClassInstance(com.ecommerce.util.loadproperty.ProductLoaderConstant.FILE_ACCESS_API);
        }
        return fileAccessAPI;
    }

    public static Object getImplClassInstance(String className) {
        try {
            className = PropertyLoader.getProperty(ProductLoaderConstant.FILE_ACCESS_API);
           if(className !=null && !className.isEmpty()) {
                return Class.forName(className).getDeclaredConstructor().newInstance();
            }
        } catch (Exception e) {
            LOGGER.severe("Failed to load class: " + className + " due to " + e.getMessage());
        }
        return null;
    }
}
