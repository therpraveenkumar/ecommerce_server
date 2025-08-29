package com.as.ecommerce.logging;


import java.util.logging.Logger;

public class LoggerHandler {
    private static final String ECommerce = "ECommerce";
    private static final String FilterLogger = "FilterLogger";

    public static Logger getECommerceLogger(){
        return Logger.getLogger(ECommerce);
    }

    public static Logger getFilterLogger(){
        return Logger.getLogger(FilterLogger);
    }
}
