package com.ecommerce.service;

import org.json.JSONObject;

public class ProductService {
    private ProductService() {
        // Private constructor to prevent instantiation
    }

    /**
     * Method to get an instance of ProductService.
     * @return ProductService instance
     */
    public static ProductService getInstance() {
        return new ProductService();
    }

    /**
     * Method to add a product.
     * @param productData JSON object containing product details
     * @return JSON object with the result of the operation
     */
    public JSONObject addProduct(JSONObject productData) {
        // Logic to add product to the database
        // This is a placeholder implementation
        JSONObject response = new JSONObject();
        response.put("status", "success");
        response.put("message", "Product added successfully.");
        return response;
    }
}
