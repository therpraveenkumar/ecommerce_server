package com.ecommerce.bean;

public class OrderItem {
    /**
     * @author praveenkumar raja
     * @version 1.0
     * @since 2025-05-22
     * */
    private int orderItemId;
    private int orderId;
    private int productId;
    private int quantity;
    private double price;
    private String createdAt;
    private String updatedAt;

    /**
     * Method user to getOrderItemId
     * @return orderItemId
     * */
    public int getOrderItemId() {
        return orderItemId;
    }

    /**
     * Method user to setOrderItemId
     * @Param orderItemId
     * */
    public void setOrderItemId(int orderItemId) {
        if (orderItemId < 0) {
            throw new IllegalArgumentException("Order Item ID cannot be negative");
        }
        this.orderItemId = orderItemId;
    }

    /**
     * Method user to getOrderId
     * @return orderId
     * */
    public int getOrderId() {
        return orderId;
    }

    /**
     * Method user to setOrderId
     * @Param orderId
     * */
    public void setOrderId(int orderId) {
        if (orderId < 0) {
            throw new IllegalArgumentException("Order ID cannot be negative");
        }
        this.orderId = orderId;
    }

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
     * Method user to getQuantity
     * @return quantity
     * */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Method user to setQuantity
     * @Param quantity
     * */
    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        this.quantity = quantity;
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
}
