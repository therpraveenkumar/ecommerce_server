package com.ecommerce.util;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.concurrent.ConcurrentHashMap;

public class SystemPropertyHandler {
    private static final ConcurrentHashMap<String, String> SYSTEM_PROPERTIES = new ConcurrentHashMap<>();
    private static final String SERVER_HOME_PROPERTY = "server.home"; //NO I18N

    public static String getServerHome(){
        if(SYSTEM_PROPERTIES.containsKey(SERVER_HOME_PROPERTY)){
            return SYSTEM_PROPERTIES.get(SERVER_HOME_PROPERTY);
        } else {

            Path currentRelativePath = Paths.get("");
            String serverHome = currentRelativePath.toAbsolutePath().toString();

            if (serverHome.isEmpty()) {

                throw new RuntimeException("Server home is not set. Please set the 'server.home' system property.");
            }
            serverHome = serverHome.replace(File.separator+"bin", "");
            serverHome = new File(serverHome).getAbsolutePath();
            SYSTEM_PROPERTIES.put(SERVER_HOME_PROPERTY, serverHome);
            return serverHome;
        }
    }
}
