package com.ecommerce.service;

import com.as.ecommerce.logging.LoggerHandler;
import com.ecommerce.as.common.PriceList;
import com.ecommerce.bean.Cart;
import com.ecommerce.bean.CartItem;
import com.ecommerce.bean.Client;
import com.ecommerce.dao.CartDao;
import com.ecommerce.dao.CartItemDao;
import com.ecommerce.dao.ClientDaoImple;
import com.ecommerce.tables.CLIENT;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.logging.Logger;

public class CartItemService {
    private static final Logger logger = LoggerHandler.getECommerceLogger();

    private CartItemService() {

        // Private constructor to prevent instantiation
    }

    /**
     * Method to get an instance of CartItemService.
     *
     * @return CartItemService instance
     */
    public static CartItemService getInstance() {
        return new CartItemService();
    }

    public long getCartIdByClientEmail(JSONObject jsonObject) {
        Client client = new Client();
        client.setEmail(jsonObject.getString("email"));
        JSONArray clientData = ClientDaoImple.getInstance().getClientByEmail(client);
        int clientId = clientData.getJSONObject(0).getInt(CLIENT.CLIENT_ID);
        Cart cart = new Cart();
        cart.setClientId(clientId);
        return CartDao.getInstance().addOrUpdateCart(cart);
    }

    public JSONArray getCartItemByEmail(JSONObject jsonObject) {
        long cartId = getCartIdByClientEmail(jsonObject);
        CartItem cartItem = new CartItem();
        cartItem.setCartId(cartId);
        return CartItemDao.getInstance().getCartItemsByCartId(cartItem);
    }

    public JSONObject addCartItemWorkFlow(JSONObject cartItemJson) {
        try {
            long cartId = getCartIdByClientEmail(cartItemJson);

            CartItem cartItem = new CartItem();
            cartItem.setCartId(cartId);
            cartItem.setProductId(cartItemJson.getLong("productId"));
            cartItem.setQuantity(cartItemJson.getInt("quantity"));
            boolean isCreated = CartItemDao.getInstance().addCartItem(cartItem);
            if (isCreated) {
                logger.info("Cart item added successfully: " + cartItem);
                return new JSONObject().put("status", "success").put("message", "Cart item added successfully.");
            }
        } catch (Exception e) {
            logger.severe("Error while adding cart item: " + e.getMessage());
        }
        logger.warning("Failed to add cart item: " + cartItemJson);
        return new JSONObject().put("status", "error").put("message", "Failed to add cart item.");

    }

    public JSONObject deleteCartItem(long cartItemId) {
        logger.info("Received request to delete cart item with ID: " + cartItemId);
        CartItem cartItem = new CartItem();
        cartItem.setCartItemId(cartItemId);
        return CartItemDao.getInstance().deleteCartItemById(cartItem);
    }

    public JSONObject updateCartItem(JSONObject cartItemJson) {
        logger.info("Received request to update cart item: " + cartItemJson);
        try {
            CartItem cartItem = new CartItem();
            cartItem.setCartItemId(cartItemJson.getLong("cartItemId"));
            cartItem.setQuantity(cartItemJson.getInt("quantity"));

            return CartItemDao.getInstance().updateCartItem(cartItem);
        } catch (Exception e) {
            logger.severe("Error while updating cart item: " + e.getMessage());
        }
        logger.warning("Failed to update cart item: " + cartItemJson);
        return new JSONObject().put("status", "error").put("message", "Failed to update cart item.");
    }

    public static CartItem getCartItemFromJson(JSONObject cartItemJson) {
        CartItem cartItem = new CartItem();
        cartItem.setCartId(cartItemJson.getLong("cartId"));
        cartItem.setProductId(cartItemJson.getLong("productId"));
        cartItem.setQuantity(cartItemJson.getInt("quantity"));
        return cartItem;
    }
}
