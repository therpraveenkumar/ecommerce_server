package com.ecommerce.service;

import com.as.ecommerce.logging.LoggerHandler;
import com.ecommerce.as.common.PriceList;
import com.ecommerce.bean.Cart;
import com.ecommerce.bean.Client;
import com.ecommerce.dao.CartDao;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.logging.Logger;

public class CartService {
    private static final Logger logger = LoggerHandler.getECommerceLogger();
    private CartService() {
        // Private constructor to prevent instantiation
    }

    /**
     * Method to get an instance of CartService.
     *
     * @return CartService instance
     */
    public static CartService getInstance() {
        return new CartService();
    }

    public long addCart(JSONObject cartJson) {
        Cart cart = new Cart();
        cart.setClientId(cartJson.getLong("clientId"));
        return CartDao.getInstance().addOrUpdateCart(cart);
    }

    public boolean deleteCartById(long cartId) {
        if (cartId < 0) {
            throw new IllegalArgumentException("clientId must be a positive number.");
        }
        Cart cart = new Cart();
        cart.setCartId(cartId);
        return CartDao.getInstance().deleteCartById(cart);
    }

    public JSONObject getCartByClientId(long clientId) {
        if (clientId < 0) {
            throw new IllegalArgumentException("clientId must be a positive number.");
        }
        Cart cart = new Cart();
        cart.setClientId(clientId);
        return CartDao.getInstance().getCartByClientId(cart);
    }

    public JSONObject getCartByCartId(long cartId) {
        if (cartId < 0) {
            throw new IllegalArgumentException("cartId must be a positive number.");
        }
        Cart cart = new Cart();
        cart.setCartId(cartId);
        return CartDao.getInstance().getCartByCartId(cart);
    }

    public JSONObject GetAllCarts() {
        return CartDao.getInstance().getAllCarts();
    }

    public JSONObject readCartItemHandler(JSONObject cartItemJson) {
        logger.info("Received request to read cart item: " + cartItemJson);
        try {
            JSONArray cartJson = CartItemService.getInstance().getCartItemByEmail(cartItemJson);
            if (cartJson.length() == 0) {
                logger.warning("No cart item found for the provided email.");
                return new JSONObject().put("status", "failure").put("message", "No cart item found for the provided email.");
            }
            JSONObject cartSummary = cartSummary(cartJson);
            cartSummary.put("status", "success");
            cartSummary.put("message", "Cart item read successfully.");

            long cartId = CartItemService.getInstance().getCartIdByClientEmail(cartItemJson);
            cartSummary.put("cartId", cartId);

            cartSummary.put("cartItems", cartJson);

            return cartSummary;
        } catch (Exception e) {
            logger.severe("Error while reading cart item: " + e.getMessage());
        }
        logger.warning("Failed to read cart item: " + cartItemJson);
        return new JSONObject().put("status", "failure").put("message", "Failed to read cart item.");
    }

    public static JSONObject cartSummary(JSONArray cartItemJson) {
        logger.info("Received request to get cart summary");

        JSONObject cartSummaryJson = new JSONObject();
        double totalPrice = 0.0;
        for (int i = 0; i < cartItemJson.length(); i++) {
            JSONObject item = cartItemJson.getJSONObject(i);
            double totalPricePerItem = PriceList.calculateTotalPricePerItem(item);
            item.put("totalPrice", totalPricePerItem);
            totalPrice += totalPricePerItem;
        }

        double sgst = PriceList.stateGst(totalPrice);
        double cgst = PriceList.CentralGst(totalPrice);
        double deliveryCharges = PriceList.getDeliveryCharge(totalPrice);
        double grandTotal = totalPrice + sgst + cgst + deliveryCharges;

        cartSummaryJson.put("totalPrice", grandTotal);
        cartSummaryJson.put("subTotal", totalPrice);
        cartSummaryJson.put("sgst", sgst);
        cartSummaryJson.put("cgst", cgst);
        cartSummaryJson.put("deliveryCharges", deliveryCharges);

        return cartSummaryJson;
    }

}
