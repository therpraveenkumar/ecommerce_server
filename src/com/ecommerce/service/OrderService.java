package com.ecommerce.service;

import com.as.ecommerce.logging.LoggerHandler;
import com.ecommerce.bean.Client;
import com.ecommerce.bean.Order;
import com.ecommerce.util.EmailUtil;
import org.json.JSONObject;

import java.util.logging.Logger;

public class OrderService {
    private static final Logger LOGGER = LoggerHandler.getECommerceLogger();
    public static OrderService getInstance() {
        return new OrderService();
    }

    public JSONObject orderWorkFlow(Client client) {
        try{
            Boolean isEmailValid = EmailUtil.isValidEmail(client.getEmail());
            if(!isEmailValid) {
            }
        }catch (Exception e) {
            LOGGER.severe("Error while sending OTP email: " + e.getMessage());
            return new JSONObject().put("status", "error").put("message", "Failed to send OTP email");
        }

        return null;
    }

    public JSONObject createOrder(JSONObject orderData) {
       return null;
    }
}
