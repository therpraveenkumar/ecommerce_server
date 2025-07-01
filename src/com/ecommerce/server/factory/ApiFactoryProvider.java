package com.ecommerce.server.factory;

import com.ecommerce.server.persistence.PersistenceAPI;

public class ApiFactoryProvider {
    private static String getPersistenceAPI = null;

    public static PersistenceAPI getPersistenceAPI() {

        return (PersistenceAPI) getImpleInstance(getPersistenceAPI);
    }

    private static Object getImpleInstance(String className) {
        try {

            if(className!=null && !className.isEmpty()) {
                return Class.forName(className).newInstance();
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to create instance of " + className, e);
        }
        return null;
    }
}
