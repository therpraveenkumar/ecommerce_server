package com.ecommerce.dao;

import com.adventnet.db.api.RelationalAPI;
import com.adventnet.ds.query.*;
import com.adventnet.persistence.DataAccessException;
import com.adventnet.persistence.DataObject;
import com.adventnet.persistence.Persistence;
import com.adventnet.persistence.Row;
import com.as.ecommerce.logging.LoggerHandler;
import com.ecommerce.bean.Client;
import com.ecommerce.bean.Product;
import com.ecommerce.server.persistence.PersistenceAPIImpl;
import com.ecommerce.tables.*;
import org.json.JSONArray;
import org.json.JSONObject;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;

public class ProductDao {
    private static final Logger logger = LoggerHandler.getECommerceLogger();

    private ProductDao() {
        // Private constructor to prevent instantiation
    }

    /**
     * Method to get an instance of ProductDao.
     * @return ProductDao instance
     */
    public static ProductDao getInstance() {
        return new ProductDao();
    }
    Persistence persistence ;
    /**
     * Method to add a product to the database.
     * @param products The product object to be added
     */
    public DataObject addProduct(List<Product> products){
        try {
            DataObject dataObject = PersistenceAPIImpl.getInstance().getPersistence().constructDataObject();
            for(Product product : products) {
                Row row = new Row(PRODUCT.TABLE_NAME);
                row.set(PRODUCT.NAME, product.getProductName());
                row.set(PRODUCT.DESCRIPTION, product.getDescription());
                row.set(PRODUCT.PRICE, product.getPrice());
                row.set(PRODUCT.CATEGORY, product.getCategory());
                row.set(PRODUCT.QUANTITY, product.getStockQuantity());
                LocalDateTime nowLocal = LocalDateTime.now(ZoneId.of("UTC"));
                row.set(PRODUCT.CREATED_TIME, nowLocal.toString());
                row.set(PRODUCT.STORE_BRANCH_ID, product.getStoreBranchId());
                dataObject.addRow(row);
            }
            persistence = PersistenceAPIImpl.getInstance().getPersistence();

            logger.info("Product(s) added successfully");
            return persistence.add(dataObject);
        } catch (DataAccessException e) {
            logger.severe("Error while adding product: " + e.getMessage());
        }
        return null;
    }

    public DataObject getProduct(Criteria criteria) throws DataAccessException {

        SelectQuery selectQuery = new SelectQueryImpl(Table.getTable(PRODUCT.TABLE_NAME));
        Column selCol = Column.getColumn(PRODUCT.TABLE_NAME,"*"); //No I18N
        selectQuery.addSelectColumn(selCol);

        selCol = Column.getColumn(PRODUCT_IMAGE.TABLE_NAME,"*"); //No I18N
        selectQuery.addSelectColumn(selCol);

        selCol= Column.getColumn(FAVOURITE.TABLE_NAME,"*"); //No I18N
        selectQuery.addSelectColumn(selCol);


        Join productImageJoin = new Join(PRODUCT.TABLE_NAME, PRODUCT_IMAGE.TABLE_NAME, new String[]{PRODUCT.PRODUCT_ID}, new String[]{PRODUCT_IMAGE.PRODUCT_ID}, Join.LEFT_JOIN);
        selectQuery.addJoin(productImageJoin);

        Join favouriteJoin = new Join(PRODUCT.TABLE_NAME, FAVOURITE.TABLE_NAME, new String[]{PRODUCT.PRODUCT_ID}, new String[]{FAVOURITE.PRODUCT_ID}, Join.LEFT_JOIN);
        selectQuery.addJoin(favouriteJoin);

        if (criteria != null) {
            selectQuery.setCriteria(criteria);
        }

        try {
            String query = RelationalAPI.getInstance().getSelectSQL(selectQuery);
            logger.info("Constructed SQL Query: " + query);
        } catch (QueryConstructionException e) {
            throw new RuntimeException(e);
        }
        persistence =  PersistenceAPIImpl.getInstance().getPersistence();
        return persistence.get(selectQuery);
    }

    public JSONArray getAllProduct() {
        try {
            DataObject dataObject= getProduct(null);

            return convertDataObjectToJson(dataObject);
        } catch (DataAccessException e) {
            logger.severe("Error while fetching all products: " + e.getMessage());
        }
        return null; // Return an empty JSON object in case of error
    }

    public JSONArray getProductById(Product product) {
        try {
            Criteria criteria = new Criteria(Column.getColumn(PRODUCT.TABLE_NAME, PRODUCT.PRODUCT_ID), product.getProductId(), QueryConstants.EQUAL);
            DataObject dataObject = getProduct(criteria);
            return convertDataObjectToJson(dataObject);
        } catch (DataAccessException e) {
            logger.severe("Error in getProductById: " + e.getMessage());
        }
        return null;
    }

    public JSONArray getProductsByBranchId(Product product) {
        try {
            Criteria criteria = new Criteria(Column.getColumn(PRODUCT.TABLE_NAME, PRODUCT.STORE_BRANCH_ID), product.getStoreBranchId(), QueryConstants.EQUAL);
            DataObject dataObject = getProduct(criteria);
            return convertDataObjectToJson(dataObject);
        } catch (DataAccessException e) {
            logger.severe("Error while fetching products by branch ID: " + e.getMessage());
        }
        return null; // Return an empty JSON array in case of error
    }

    public JSONArray getFavouriteProductByClientId(Client client) {
        try {
            Criteria favCriteria = new Criteria(Column.getColumn(FAVOURITE.TABLE_NAME, FAVOURITE.CLIENT_ID), client.getId(), QueryConstants.EQUAL);
            DataObject dataObject = getProduct(favCriteria);
            return convertDataObjectToJson(dataObject);
        } catch (DataAccessException e) {
            logger.severe("Error while fetching favourite products by client ID: " + e.getMessage());
        }
        return null; // Return an empty JSON array in case of error
    }

    public JSONArray filterProduct(String query){
        Criteria criteria = new Criteria(Column.getColumn(PRODUCT.TABLE_NAME, PRODUCT.NAME), query, QueryConstants.CONTAINS, false);
        criteria = criteria.or(new Criteria(Column.getColumn(PRODUCT.TABLE_NAME, PRODUCT.DESCRIPTION), query, QueryConstants.CONTAINS, false));
        try {
            DataObject dataObject = getProduct(criteria);
            return convertDataObjectToJson(dataObject);
        } catch (DataAccessException e) {
            logger.severe("Error while filtering products: " + e.getMessage());
        }
        return null; // Return an empty JSON object in case of error
    }

    private void deleteProduct(Criteria criteria, Join[] join) throws DataAccessException {
        if(criteria == null) {
            throw new IllegalArgumentException("Criteria cannot be null for delete operation");
        }

        DeleteQuery deleteQuery = new DeleteQueryImpl(PRODUCT.TABLE_NAME);
        if (join != null) {
            for(Join j : join) {
                deleteQuery.addJoin(j);
            }
        }
        deleteQuery.setCriteria(criteria);
        persistence = PersistenceAPIImpl.getInstance().getPersistence();
        persistence.delete(deleteQuery);
        logger.info("Product(s) deleted successfully with criteria: " + criteria);
    }

    /**
     * Method to delete a product by its ID.
     * @param product ID of the product to be deleted
     * @throws DataAccessException if there is an error during the delete operation
     */
    public void deleteProductById(Product product) throws DataAccessException {
        Criteria criteria = new Criteria(Column.getColumn(PRODUCT.TABLE_NAME, PRODUCT.PRODUCT_ID), product.getProductId(), QueryConstants.EQUAL);
        deleteProduct(criteria,null);
        logger.info("Product with ID: " + product.getProductId() + " deleted successfully.");
    }

    public void deleteProductByClientId(Client client) throws DataAccessException {
        Join branchJoin = new Join(PRODUCT.TABLE_NAME, BRANCH.TABLE_NAME, new String[]{PRODUCT.STORE_BRANCH_ID}, new String[]{BRANCH.CLIENT_ID}, Join.INNER_JOIN);
        Join clientJoin = new Join(BRANCH.TABLE_NAME, CLIENT.TABLE_NAME, new String[]{BRANCH.CLIENT_ID}, new String[]{CLIENT.CLIENT_ID}, Join.INNER_JOIN);

        Criteria criteria = new Criteria(Column.getColumn(CLIENT.TABLE_NAME, CLIENT.CLIENT_ID), client.getId(), QueryConstants.EQUAL);

        deleteProduct(criteria, new Join[]{branchJoin, clientJoin});
        logger.info("Products for Client ID: " + client.getId() + " deleted successfully.");
    }

    public void deleteProductByBranchId(Product product) throws DataAccessException {
        Criteria criteria = new Criteria(Column.getColumn(PRODUCT.TABLE_NAME, PRODUCT.STORE_BRANCH_ID), product.getProductId(), QueryConstants.EQUAL);
        deleteProduct(criteria, null);
        logger.info("Products for Branch ID: " + product.getProductId() + " deleted successfully.");
    }

    /**
     * Method to convert DataObject to JSON.
     * @param dataObject DataObject containing product details
     * @return JSONObject with product details
     */
    public static JSONArray convertDataObjectToJson(DataObject dataObject) {
        JSONArray jsonObject = new JSONArray();
        try {
            if (dataObject != null && !dataObject.isEmpty()) {
                for (Iterator it = dataObject.getRows(PRODUCT.TABLE_NAME); it.hasNext(); ) {
                    Row row = (Row) it.next();
                    JSONObject productJson = new JSONObject();
                    long productId = (Long) row.get(PRODUCT.PRODUCT_ID);
                    productJson.put(PRODUCT.PRODUCT_ID, row.get(PRODUCT.PRODUCT_ID_INDEX));
                    productJson.put(PRODUCT.NAME, row.get(PRODUCT.NAME_INDEX));
                    productJson.put(PRODUCT.DESCRIPTION, row.get(PRODUCT.DESCRIPTION_INDEX));
                    productJson.put(PRODUCT.PRICE, row.get(PRODUCT.PRICE_INDEX));
                    productJson.put(PRODUCT.CATEGORY, row.get(PRODUCT.CATEGORY_INDEX));
                    productJson.put(PRODUCT.QUANTITY, row.get(PRODUCT.QUANTITY_INDEX));
                    productJson.put(PRODUCT.CREATED_TIME, row.get(PRODUCT.CREATED_TIME_INDEX));
                    productJson.put(PRODUCT.UPDATED_TIME, row.get(PRODUCT.UPDATED_TIME_INDEX));

                    Iterator productImageIterator = dataObject.getRows(PRODUCT_IMAGE.TABLE_NAME, new Criteria(
                            Column.getColumn(PRODUCT_IMAGE.TABLE_NAME, PRODUCT_IMAGE.PRODUCT_ID),
                            productId,
                            QueryConstants.EQUAL
                    ));
                    JSONArray imagesArray = new JSONArray();
                    while (productImageIterator.hasNext()) {
                        logger.info("Processing product image row");
                        Row imageRow = (Row) productImageIterator.next();
                        JSONObject imageJson = new JSONObject();
                        imageJson.put(PRODUCT_IMAGE.PRODUCT_IMAGE_ID, imageRow.get(PRODUCT_IMAGE.PRODUCT_IMAGE_ID));
                        imageJson.put(PRODUCT_IMAGE.IMAGE_PATH, imageRow.get(PRODUCT_IMAGE.IMAGE_PATH));
                        logger.info("Converted image to JSON: " + imageJson);
                        imagesArray.put(imageJson);
                    }

                    Iterator favouriteProductIterator = dataObject.getRows(FAVOURITE.TABLE_NAME, new Criteria(
                            Column.getColumn(FAVOURITE.TABLE_NAME, FAVOURITE.FAVOURITE_ID),
                            productId,
                            QueryConstants.EQUAL
                    ));

                    while(favouriteProductIterator.hasNext()) {
                        Row favRow = (Row) favouriteProductIterator.next();
                        productJson.put(FAVOURITE.FAVOURITE_ID, favRow.get(FAVOURITE.FAVOURITE_ID));
                    }

                    productJson.put("images", imagesArray);
                    logger.info("Converted product to JSON: " + imagesArray);
                    jsonObject.put(productJson);
                }
            }
        } catch (DataAccessException e) {
            logger.severe("Error while converting DataObject to JSON: " + e.getMessage());
        }
        return jsonObject;
    }
}
