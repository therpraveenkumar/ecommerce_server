package com.ecommerce.dao;

import com.adventnet.ds.query.*;
import com.adventnet.meagentframework.MEAPPLICATIONAGENTSTATUS;
import com.adventnet.persistence.DataAccessException;
import com.adventnet.persistence.DataObject;
import com.adventnet.persistence.Persistence;
import com.adventnet.persistence.Row;
import com.as.ecommerce.logging.LoggerHandler;
import com.ecommerce.bean.Cart;
import com.ecommerce.server.persistence.PersistenceAPIImpl;
import com.ecommerce.tables.CART;
import com.ecommerce.tables.PRODUCT;
import org.json.JSONObject;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CartDao {
    Persistence persistence;
    private static final java.util.logging.Logger logger = LoggerHandler.getECommerceLogger();
    private CartDao() {
        // Private constructor to prevent instantiation
    }

    /**
     * Method to get an instance of CartDao.
     * @return CartDao instance
     */
    public static CartDao getInstance() {
        return new CartDao();
    }

    private DataObject getCartDataObject(Criteria criteria) throws DataAccessException {
        persistence = PersistenceAPIImpl.getInstance().getPersistence();
        return persistence.get(CART.TABLE_NAME, criteria);
    }

    /**
     * Method to add or update a cart for a client.
     * If the cart already exists, it returns the existing cart ID.
     * If not, it creates a new cart and returns the new cart ID.
     * @param cart The Cart object containing client details.
     * @return The cart ID of the added or updated cart.
     */
    public long addOrUpdateCart(Cart cart) {
        try {
            DataObject dataObject = PersistenceAPIImpl.getInstance().getPersistence().constructDataObject();

            Criteria criteria = new Criteria(Column.getColumn(CART.TABLE_NAME, CART.CLIENT_ID), cart.getClientId(), QueryConstants.EQUAL);
            Row existingRow = getCartDataObject(criteria).getRow(CART.TABLE_NAME, criteria);
            if (existingRow != null) {
                logger.info("Cart already existing: " + cart);
                return Long.parseLong(existingRow.get(CART.CART_ID_INDEX).toString()); // Return the updated cart ID
            }else {
                Row row = new Row(CART.TABLE_NAME);
                row.set(CART.CLIENT_ID, cart.getClientId());
                row.set(CART.CREATED_TIME, LocalDateTime.now(ZoneId.of("UTC")).toString());
                dataObject.addRow(row);

                dataObject = persistence.add(dataObject);
                logger.info("Creating new cart for client: " + dataObject.getFirstRow(CART.TABLE_NAME).get(CART.CART_ID_INDEX));
                return dataObject.getFirstRow(CART.TABLE_NAME).getLong(CART.CART_ID_INDEX);
            }
        } catch (DataAccessException e) {
            logger.severe("Error while adding Cart: " + e.getMessage());
            return -1;
        }
    }

    public JSONObject getCartByClientId(Cart cart) {
        if (cart.getClientId() < 0) {
            throw new IllegalArgumentException("clientId must be a positive number.");
        }
        try {
            Criteria criteria = new Criteria(Column.getColumn(CART.TABLE_NAME, CART.CLIENT_ID), cart.getClientId(), QueryConstants.EQUAL);
            DataObject dataObject = getCartDataObject(criteria);
            if (dataObject.isEmpty()) {
                logger.info("No cart found for client ID: " + cart.getClientId());
                return null;
            }
            return dbToJsonObject(dataObject);
        } catch (DataAccessException e) {
            logger.severe("Error while retrieving Cart: " + e.getMessage());
            return null;
        }
    }

    public JSONObject getCartByCartId(Cart cart) {
        if (cart.getCartId() < 0) {
            throw new IllegalArgumentException("cartId must be a positive number.");
        }
        try {
            Criteria criteria = new Criteria(Column.getColumn(CART.TABLE_NAME, CART.CART_ID), cart.getCartId(), QueryConstants.EQUAL);
            DataObject dataObject = getCartDataObject(criteria);
            if (dataObject.isEmpty()) {
                logger.info("No cart found for cart ID: " + cart.getCartId());
                return null;
            }

            return dbToJsonObject(dataObject);
        } catch (DataAccessException e) {
            logger.severe("Error while retrieving Cart: " + e.getMessage());
            return null;
        }
    }

    public JSONObject getAllCarts() {
        try {
            DataObject dataObject = getCartDataObject(null);
            if (dataObject.isEmpty()) {
                logger.info("No carts found.");
                return new JSONObject();
            }
            return dbToJsonObject(dataObject);
        } catch (DataAccessException e) {
            logger.severe("Error while retrieving all Carts: " + e.getMessage());
            return new JSONObject();
        }
    }


    /**
     * Method to delete a cart by client ID.
     * @param cart The ID of the cart to be deleted.
     * @return true if the cart was successfully deleted, false otherwise.
     */
    public boolean deleteCartById(Cart cart) {

        try {
            DeleteQuery deleteQuery = new DeleteQueryImpl(CART.TABLE_NAME);
            Criteria criteria = new Criteria(Column.getColumn(CART.TABLE_NAME, CART.CART_ID), cart.getCartId(), QueryConstants.EQUAL);
            deleteQuery.setCriteria(criteria);
            persistence = PersistenceAPIImpl.getInstance().getPersistence();
            persistence.delete(deleteQuery);
            logger.info("Cart deleted for cart ID: " + cart.getCartId());
            return true;
        } catch (DataAccessException e) {
            logger.severe("Error while deleting Cart: " + e.getMessage());
            return false;
        }
    }

    public static JSONObject dbToJsonObject(DataObject dataObject) {
        JSONObject jsonObject = new JSONObject();
        try {
            Iterator iterator = dataObject.getRows(CART.TABLE_NAME);
            while (iterator.hasNext()) {
                Row row = (Row) iterator.next();
                JSONObject cartJson = new JSONObject();
                cartJson.put("cartId", row.get(CART.CART_ID));
                cartJson.put("clientId", row.get(CART.CLIENT_ID));
                cartJson.put("createdTime", row.get(CART.CREATED_TIME));
                jsonObject.put(String.valueOf(row.get(CART.CART_ID)), cartJson);
            }
        } catch (DataAccessException e) {
            logger.severe("Error while converting DataObject to Cart list: " + e.getMessage());
        }
        return jsonObject;
    }
}
