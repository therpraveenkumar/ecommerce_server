package com.ecommerce.bean;

import java.util.List;

public class Product {
    /**
     * @author praveenkumar raja
     * @version 1.0
     * @since 2025-05-22
     * */
    private int productId;
    private String productName;
    private String description;
    private double price;
    private int stockQuantity;
    private String createdAt;
    private String updatedAt;
    private int storeBranchId;
    private String category;
    private List<ProductImage> productImages;

    /**
     * Method user to getProductId
     * @return productId
     * */
    public int getProductId() {
        return productId;
    }

    /**
     * Method user to setProductId
     * @Param productId
     * */
    public void setProductId(int productId) {
        if (productId < 0) {
            throw new IllegalArgumentException("Product ID cannot be negative");
        }
        this.productId = productId;
    }

    /**
     * Method user to getProductName
     * @return productName
     * */
    public String getProductName() {
        return productName;
    }

    /**
     * Method user to setProductName
     * @Param productName
     * */
    public void setProductName(String productName) {
        if (productName == null || productName.isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be null or empty");
        }
        this.productName = productName;
    }

    /**
     * Method user to getDescription
     * @return description
     * */
    public String getDescription() {
        return description;
    }

    /**
     * Method user to setDescription
     * @Param description
     * */
    public void setDescription(String description) {
        if (description == null || description.isEmpty()) {
            throw new IllegalArgumentException("Description cannot be null or empty");
        }
        this.description = description;
    }

    /**
     * Method user to getPrice
     * @return price
     * */
    public double getPrice() {
        return price;
    }

    /**
     * Method user to setPrice
     * @Param price
     * */
    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.price = price;
    }

    /**
     * Method user to getStockQuantity
     * @return stockQuantity
     * */
    public int getStockQuantity() {
        return stockQuantity;
    }

    /**
     * Method user to setStockQuantity
     * @Param stockQuantity
     * */
    public void setStockQuantity(int stockQuantity) {
        if (stockQuantity < 0) {
            throw new IllegalArgumentException("Stock quantity cannot be negative");
        }
        this.stockQuantity = stockQuantity;
    }

    /**
     * Method user to getCreatedAt
     * @return createdAt
     * */
    public String getCreatedAt() {
        return createdAt;
    }

    /**
     * Method user to setCreatedAt
     * @Param createdAt
     * */
    public void setCreatedAt(String createdAt) {
        if (createdAt == null || createdAt.isEmpty()) {
            throw new IllegalArgumentException("Created At cannot be null or empty");
        }
        this.createdAt = createdAt;
    }

    /**
     * Method user to getUpdatedAt
     * @return updatedAt
     * */
    public String getUpdatedAt() {
        return updatedAt;
    }

    /**
     * Method user to setUpdatedAt
     * @Param updatedAt
     * */
    public void setUpdatedAt(String updatedAt) {
        if (updatedAt == null || updatedAt.isEmpty()) {
            throw new IllegalArgumentException("Updated At cannot be null or empty");
        }
        this.updatedAt = updatedAt;
    }

    /**
     * Method user to getStoreBranchId
     * @return storeBranchId
     * */
    public int getStoreBranchId() {
        return storeBranchId;
    }

    /**
     * Method user to setStoreBranchId
     * @Param storeBranchId
     * */
    public void setStoreBranchId(int storeBranchId) {
        if (storeBranchId < 0) {
            throw new IllegalArgumentException("Store Branch ID cannot be negative");
        }
        this.storeBranchId = storeBranchId;
    }

    /**
     * Method user to getCategory
     * @return category
     * */
    public String getCategory() {
        return category;
    }

    /**
     * Method user to setCategory
     * @Param category
     * */
    public void setCategory(String category) {
        if (category == null || category.isEmpty()) {
            throw new IllegalArgumentException("Category cannot be null or empty");
        }
         if (category.length() > 50) {
            throw new IllegalArgumentException("Category name is too long");
        }
         if (!category.matches("[a-zA-Z0-9 ]+")) {
            throw new IllegalArgumentException("Category name contains invalid characters");
        }
         if (category.length() < 3) {
            throw new IllegalArgumentException("Category name is too short");
        }

        this.category = category;
    }

    public List<ProductImage> getProductImages() {
        return productImages;
    }

    public void setProductImages(List<ProductImage> productImages) {
        this.productImages = productImages;
    }
}
