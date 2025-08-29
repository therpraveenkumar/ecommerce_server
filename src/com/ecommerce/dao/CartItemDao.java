package com.ecommerce.dao;

import com.adventnet.db.api.RelationalAPI;
import com.adventnet.ds.query.*;
import com.adventnet.persistence.DataAccessException;
import com.adventnet.persistence.DataObject;
import com.adventnet.persistence.Persistence;
import com.adventnet.persistence.Row;
import com.as.ecommerce.logging.LoggerHandler;
import com.ecommerce.bean.CartItem;
import com.ecommerce.bean.Client;
import com.ecommerce.server.persistence.PersistenceAPIImpl;
import com.ecommerce.tables.CART;
import com.ecommerce.tables.CARTITEMS;
import com.ecommerce.tables.PRODUCT;
import org.json.JSONArray;
import org.json.JSONObject;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import static com.adventnet.ds.query.Join.INNER_JOIN;

public class CartItemDao {
    private static final java.util.logging.Logger logger = LoggerHandler.getECommerceLogger();
    private CartItemDao() {
        // Private constructor to prevent instantiation
    }

    /**
     * Method to get an instance of CartItemDao.
     * @return CartItemDao instance
     */
    public static CartItemDao getInstance() {
        return new CartItemDao();
    }

    public boolean addCartItem(CartItem cartItem) {
        Persistence persistence = PersistenceAPIImpl.getInstance().getPersistence();
        try {
            DataObject dataObject = persistence.constructDataObject();
            Row row = new Row(CARTITEMS.TABLE_NAME);
            row.set(CARTITEMS.CART_ID, cartItem.getCartId());
            row.set(CARTITEMS.PRODUCT_ID, cartItem.getProductId());
            row.set(CARTITEMS.QUANTITY, cartItem.getQuantity());
            row.set(CARTITEMS.CREATED_TIME, LocalDateTime.now(ZoneId.of("UTC")).toString());
            dataObject.addRow(row);
            persistence.add(dataObject);
            logger.info("Cart item added successfully: " + row);
            return true;
        } catch (Exception e) {
            logger.severe("Error while adding cart item: " + e.getMessage());
            return false;
        }
    }

    private DataObject getCartItemDataObject(Criteria criteria){
        try {
            Persistence persistence = PersistenceAPIImpl.getInstance().getPersistence();

            SelectQuery selectQuery = new SelectQueryImpl(Table.getTable(CARTITEMS.TABLE_NAME));
            List<Column> productNameCol = new ArrayList<>();
            productNameCol.add(Column.getColumn(CARTITEMS.TABLE_NAME, "*"));
            productNameCol.add(Column.getColumn(PRODUCT.TABLE_NAME, "*"));

            selectQuery.addSelectColumns(productNameCol);
            Join cartJoin = new Join(CARTITEMS.TABLE_NAME, CART.TABLE_NAME, new String[]{CARTITEMS.CART_ID}, new String[]{CART.CART_ID}, Join.INNER_JOIN);
            Join productJoin = new Join(CARTITEMS.TABLE_NAME, PRODUCT.TABLE_NAME, new String[]{CARTITEMS.PRODUCT_ID}, new String[]{PRODUCT.PRODUCT_ID}, INNER_JOIN);

            selectQuery.addJoin(cartJoin);
            selectQuery.addJoin(productJoin);

            if(criteria!=null)
                selectQuery.setCriteria(criteria);

            selectQuery.setCriteria(criteria);
            String sqlQuery = RelationalAPI.getInstance().getSelectSQL(selectQuery);
            logger.info("SQL Query: " + sqlQuery);
            return persistence.get(selectQuery);

        } catch (DataAccessException | QueryConstructionException e) {
            logger.severe("Error while fetching cart items: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public JSONArray getCartItemsByCartId(CartItem cartItem) {

        Criteria criteria = new Criteria(Column.getColumn(CARTITEMS.TABLE_NAME, CARTITEMS.CART_ID), cartItem.getCartId(), QueryConstants.EQUAL);

        return convertDOToJson(getCartItemDataObject(criteria));
    }

    public JSONArray getCartItemByClientId(Client client) {

        Criteria criteria = new Criteria(Column.getColumn(CART.TABLE_NAME, CART.CLIENT_ID), client.getId(), QueryConstants.EQUAL);

        return convertDOToJson(getCartItemDataObject(criteria));
    }

    private boolean deleteCartItem(Criteria criteria) {
        Persistence persistence = PersistenceAPIImpl.getInstance().getPersistence();
        try {
            DeleteQuery deleteQuery = new DeleteQueryImpl(CARTITEMS.TABLE_NAME);
            if (criteria == null) {
                logger.warning("No criteria provided for deletion, deleting all cart items.");
                return false; // Avoid deleting all items without criteria
            } else {
                deleteQuery.setCriteria(criteria);
            }
            persistence.delete(deleteQuery);
            logger.info("Cart item deleted successfully with criteria: " + criteria);
            return true;
        } catch (DataAccessException e) {
            logger.severe("Error while deleting cart item: " + e.getMessage());
            return false;
        }
    }

    public JSONObject deleteCartItemById(CartItem cartItem) {
        Criteria criteria = new Criteria(Column.getColumn(CARTITEMS.TABLE_NAME, CARTITEMS.CART_ITEM_ID), cartItem.getCartItemId(), QueryConstants.EQUAL);
        boolean isDeleted = deleteCartItem(criteria);
        if(isDeleted){
            logger.info("Cart item deleted successfully: " + cartItem);
            return new JSONObject().put("status", "success").put("message", "Cart item deleted successfully.");
        } else {
            logger.warning("Failed to delete cart item: " + cartItem);
            return new JSONObject().put("status", "error").put("message", "Failed to delete cart item.");
        }
    }

    private boolean updateCartItemDO(Criteria criteria, Row row) {
        Persistence persistence = PersistenceAPIImpl.getInstance().getPersistence();
        try {
            DataObject dataObject = persistence.get(CARTITEMS.TABLE_NAME, criteria);
            if (dataObject.isEmpty()) {
                logger.warning("No cart item found for update with criteria: " + criteria);
                return false;
            }
            Row existingRow = dataObject.getRow(CARTITEMS.TABLE_NAME);
            existingRow.set(CARTITEMS.QUANTITY, row.get(CARTITEMS.QUANTITY));
            existingRow.set(CARTITEMS.UPDATED_TIME, LocalDateTime.now(ZoneId.of("UTC")).toString());

            dataObject.updateRow(existingRow);
            persistence.update(dataObject);
            logger.info("Cart item updated successfully: " + row);
            return true;
        } catch (DataAccessException e) {
            logger.severe("Error while updating cart item: " + e.getMessage());
            return false;
        }
    }

    public JSONObject updateCartItem(CartItem cartItem) {
        Criteria criteria = new Criteria(Column.getColumn(CARTITEMS.TABLE_NAME, CARTITEMS.CART_ITEM_ID), cartItem.getCartItemId(), QueryConstants.EQUAL);
        Row row = new Row(CARTITEMS.TABLE_NAME);
        row.set(CARTITEMS.QUANTITY, cartItem.getQuantity());

        boolean isUpdated = updateCartItemDO(criteria, row);
        if(isUpdated){
            logger.info("Cart item updated successfully: " + cartItem);
            return new JSONObject().put("status", "success").put("message", "Cart item updated successfully.");
        } else {
            logger.warning("Failed to update cart item: " + cartItem);
            return new JSONObject().put("status", "error").put("message", "Failed to update cart item.");
        }
    }

    public static JSONArray convertDOToJson(DataObject dataObject){
        JSONArray cartItems = new JSONArray();

        if (dataObject != null) {
            try {
                Iterator rowIterator = dataObject.getRows(CARTITEMS.TABLE_NAME);
                while (rowIterator.hasNext()) {
                    Row row = (Row) rowIterator.next();
                    long productId = (Long) row.get(CARTITEMS.PRODUCT_ID);

                    // Now use productId to get the product row
                    Row productRow = dataObject.getRow(PRODUCT.TABLE_NAME, new Criteria(
                            Column.getColumn(PRODUCT.TABLE_NAME, PRODUCT.PRODUCT_ID),
                            productId,
                            QueryConstants.EQUAL
                    ));

                    JSONObject itemJson = new JSONObject();
                    itemJson.put("cartItemId", row.get(CARTITEMS.CART_ITEM_ID));
                    itemJson.put("cartId", row.get(CARTITEMS.CART_ID));
                    itemJson.put("productId", row.get(CARTITEMS.PRODUCT_ID));
                    itemJson.put("quantity", row.get(CARTITEMS.QUANTITY));
                    itemJson.put("price", productRow.get(PRODUCT.PRICE));
                    itemJson.put("productName", productRow.get(PRODUCT.NAME));
                    cartItems.put( itemJson);
                }
            } catch (DataAccessException e) {
                throw new RuntimeException(e);
            }
        }
        return cartItems;
    }

}
