package com.ecommerce.service;

import com.adventnet.persistence.DataAccessException;
import com.adventnet.persistence.DataObject;
import com.as.ecommerce.logging.LoggerHandler;
import com.ecommerce.bean.Client;
import com.ecommerce.bean.Product;
import com.ecommerce.dao.ProductDao;
import com.ecommerce.service.asset.AssetHandler;
import com.ecommerce.tables.PRODUCT;
import com.ecommerce.tables.PRODUCT_IMAGE;
import org.json.JSONArray;
import org.json.JSONObject;

import javax.servlet.http.Part;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class ProductService {
    private static final Logger LOGGER = LoggerHandler.getECommerceLogger();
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

    public JSONObject addProductWorkflow(JSONObject productData,List<Part> files) {
        DataObject productObject = addProduct(new JSONArray().put(productData));
        boolean isUploaded = false;
        try {
            int productId = Integer.parseInt(String.valueOf(productObject.getFirstRow(PRODUCT.TABLE_NAME).get(PRODUCT.PRODUCT_ID)));
            if(productId!=-1)
                isUploaded=true;
            if(files!=null && !files.isEmpty() && isUploaded) {
                List<String> uploadPath = AssetHandler.uploadProductImages(files);
                isUploaded = ProductImageService.getInstance().addProductImages(uploadPath,productId);
            }
        } catch (DataAccessException e) {
            throw new RuntimeException(e);
        }

        if(isUploaded) {
            return new JSONObject().put("status", "success").put("message", "Product added successfully");
        } else {
            return new JSONObject().put("status", "failure").put("message", "Error while adding product");
        }
    }

    /**
     * Method to add a product.
     * @param productData JSON object containing product details
     * @return JSON object with the result of the operation
     */
    public DataObject addProduct(JSONArray productData) {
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

    public JSONObject deleteProductsByClientId(Long clientId) {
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
        product.setProductName(productData.getString(PRODUCT.NAME));
        product.setDescription(productData.getString(PRODUCT.DESCRIPTION));
        product.setPrice(Double.parseDouble(productData.getString(PRODUCT.PRICE)));
        product.setStockQuantity(Integer.parseInt(productData.getString(PRODUCT.QUANTITY)));
        product.setCategory(productData.getString(PRODUCT.CATEGORY));
        String createdTime = productData.optString(PRODUCT.CREATED_TIME, "");
        if(!createdTime.isEmpty())
            product.setCreatedAt(productData.optString(PRODUCT.CREATED_TIME,""));
        String updatedTime = productData.optString(PRODUCT.UPDATED_TIME, "");
        if(!updatedTime.isEmpty())
            product.setUpdatedAt(updatedTime);
        product.setStoreBranchId(Integer.parseInt(productData.getString(PRODUCT.STORE_BRANCH_ID)));
        int productId = Integer.parseInt(productData.optString(PRODUCT.PRODUCT_ID, "-1"));
        if(productId != -1) {
            product.setProductId(productId);
        }
        return product;
    }
}
