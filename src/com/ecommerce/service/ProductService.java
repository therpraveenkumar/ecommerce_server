package com.ecommerce.service;

import com.adventnet.persistence.DataAccessException;
import com.ecommerce.bean.Client;
import com.ecommerce.bean.Product;
import com.ecommerce.dao.ProductDao;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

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
    public boolean addProduct(JSONArray productData) {
        List<Product> products = new ArrayList<>();
        for(int i = 0; i < productData.length(); i++) {
            JSONObject productJson = productData.getJSONObject(i);
            Product product = convertJsonToProduct(productJson);
            products.add(product);
        }
        return ProductDao.getInstance().addProduct(products);
    }

    public JSONArray getAllProducts() {
        return ProductDao.getInstance().getAllProduct();
    }

    public JSONArray getProductById(int productId) {
        Product product = new Product();
        product.setProductId(productId);
        return ProductDao.getInstance().getProductById(product);
    }

    public JSONArray getProductsByBranchId(int branchId) {
        Product product = new Product();
        product.setStoreBranchId(branchId);
        return ProductDao.getInstance().getProductsByBranchId(product);
    }

    public JSONObject deleteProduct(int productId) {
        try {
            Product product = new Product();
            product.setProductId(productId);
            ProductDao.getInstance().deleteProductById(product);
            return new JSONObject().put("status", "success").put("message", "Product deleted successfully");
        } catch (DataAccessException e) {
            return new JSONObject().put("status", "error").put("message", e.getMessage());
        }
    }

    public JSONObject deleteProductsByBranchId(int branchId) {
        try {
            Product product = new Product();
            product.setStoreBranchId(branchId);
            ProductDao.getInstance().deleteProductByBranchId(product);
            return new JSONObject().put("status", "success").put("message", "Products deleted successfully for branch ID: " + branchId);
        } catch (DataAccessException e) {
            return new JSONObject().put("status", "error").put("message", e.getMessage());
        }
    }

    public JSONObject deleteProductsByClientId(int clientId) {
        try {
            Client client = new Client();
            client.setId(clientId);
            ProductDao.getInstance().deleteProductByClientId(client);
            return new JSONObject().put("status", "success").put("message", "Products deleted successfully for client ID: " + clientId);
        } catch (DataAccessException e) {
            return new JSONObject().put("status", "error").put("message", e.getMessage());
        }
    }

    public JSONArray filterProducts(String query) {
        return ProductDao.getInstance().filterProduct(query);
    }

    public static Product convertJsonToProduct(JSONObject productData) {
        Product product = new Product();
        product.setProductName(productData.getString("name"));
        product.setDescription(productData.getString("description"));
        product.setPrice(productData.getDouble("price"));
        product.setStockQuantity(productData.getInt("stockQuantity"));
        product.setCategory(productData.getString("category"));
        String createdTime = productData.optString("createdTime", "");
        if(!createdTime.isEmpty())
            product.setCreatedAt(productData.optString("createdAt",""));
        String updatedTime = productData.optString("updatedTime", "");
        if(!updatedTime.isEmpty())
            product.setUpdatedAt(updatedTime);
        product.setStoreBranchId(productData.getInt("storeBranchId"));
        int productId = productData.optInt("id", -1);
        if(productId != -1) {
            product.setProductId(productId);
        }

        return product;
    }
}
