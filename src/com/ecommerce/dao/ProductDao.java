package com.ecommerce.dao;

import com.adventnet.persistence.DataAccessException;
import com.adventnet.persistence.DataObject;
import com.ecommerce.bean.Product;
import com.ecommerce.server.persistence.PersistenceAPI;
import com.ecommerce.server.persistence.PersistenceAPIImpl;

public class ProductDao {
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

    /*     * Method to add a product.
     * @param productData JSON object containing product details
     * @return JSON object with the result of the operation
     */
    public void addProduct(Product product) throws DataAccessException {
        // Logic to add product to the database
        // This is a placeholder implementation
        // You would typically interact with the database here
        DataObject dataObject = PersistenceAPIImpl.getInstance().getPersistence().constructDataObject();
        System.out.println("Product added successfully: " + product);
    }
}
