package com.ecommerce.as.common;

import org.json.JSONObject;

public class PriceList {
    public static final double SGST = 0.05; // 5% SGST
    public static final double CGST = 0.05; // 5% CGST

    public static final double deliveryCharge = 50.0; // Flat delivery charge
    public static final double minimumOrderValue = 500.0; // Minimum order value for free delivery

    public static double calculateTotalPricePerItem(JSONObject cartItemJson) {
        double totalPrice = 0.0;
        int quantity = cartItemJson.getInt("quantity");
        double price = cartItemJson.getDouble("price");
        totalPrice += quantity * price;

        return totalPrice;
    }

    public static double stateGst(double totalPrice) {
        double stateGst = 0.0;
        if (totalPrice > 0) {
            stateGst = totalPrice * SGST; // Assuming 5% state GST
        }
        return stateGst;
    }

    public static double CentralGst(double totalPrice){
        double centralGst = 0.0;
        if(totalPrice>0.0)
            centralGst = totalPrice * CGST;
        return centralGst;
    }

    public static double getDeliveryCharge(double totalPrice){
        if(totalPrice<minimumOrderValue)
            return deliveryCharge;
        return  0.0;
    }
}
