package com.ecommerce.bean;

public class Order {
    /**
     * @author praveenkumar raja
     * @version 1.0
     * @since 2025-05-22
     */

    private int orderId;
    private int clientId;
    private String orderDate;
    private String orderStatus;
    private double orderTotal;
    private String orderUpdatedAt;
    private String paymentMethod;
    private String paymentStatus;

    /**
     * Method user to getOrderId
     * @return orderId
     */
    public int getOrderId() {
        return orderId;
    }

    /**
     * Method user to setOrderId
     * @Param orderId
     */
    public void setOrderId(int orderId) {
        if (orderId < 0) {
            throw new IllegalArgumentException("Order ID cannot be negative");
        }
        this.orderId = orderId;
    }

    /**
     * Method user to getClientId
     * @return clientId
     */
    public int getClientId() {
        return clientId;
    }

    /**
     * Method user to setClientId
     * @Param clientId
     */
    public void setClientId(int clientId) {
        if (clientId < 0) {
            throw new IllegalArgumentException("Client ID cannot be negative");
        }
        this.clientId = clientId;
    }

    /**
     * Method user to getOrderDate
     * @return orderDate
     */
    public String getOrderDate() {
        return orderDate;
    }

    /**
     * Method user to setOrderDate
     * @Param orderDate
     */
    public void setOrderDate(String orderDate) {
        if (orderDate == null || orderDate.isEmpty()) {
            throw new IllegalArgumentException("Order date cannot be null or empty");
        }
        this.orderDate = orderDate;
    }

    /**
     * Method user to getOrderStatus
     * @return orderStatus
     */
    public String getOrderStatus() {
        return orderStatus;
    }

    /**
     * Method user to setOrderStatus
     * @Param orderStatus
     */
    public void setOrderStatus(String orderStatus) {
        if (orderStatus == null || orderStatus.isEmpty()) {
            throw new IllegalArgumentException("Order status cannot be null or empty");
        }
        this.orderStatus = orderStatus;
    }

    /**
     * Method user to getOrderTotal
     * @return orderTotal
     */
    public double getOrderTotal() {
        return orderTotal;
    }

    /**
     * Method user to setOrderTotal
     * @Param orderTotal
     */
    public void setOrderTotal(double orderTotal) {
        if (orderTotal < 0) {
            throw new IllegalArgumentException("Order total cannot be negative");
        }
        this.orderTotal = orderTotal;
    }

    /**
     * Method user to getOrderUpdatedAt
     * @return orderUpdatedAt
     */
    public String getOrderUpdatedAt() {
        return orderUpdatedAt;
    }
    /**
     * Method user to setOrderUpdatedAt
     * @Param orderUpdatedAt
     */
    public void setOrderUpdatedAt(String orderUpdatedAt) {
        if (orderUpdatedAt == null || orderUpdatedAt.isEmpty()) {
            throw new IllegalArgumentException("Order updated date cannot be null or empty");
        }
        this.orderUpdatedAt = orderUpdatedAt;
    }

    /**
     * Method user to getPaymentMethod
     * @return paymentMethod
     */
    public String getPaymentMethod() {
        return paymentMethod;
    }

    /**
     * Method user to setPaymentMethod
     * @Param paymentMethod
     */
    public void setPaymentMethod(String paymentMethod) {
        if (paymentMethod == null || paymentMethod.isEmpty()) {
            throw new IllegalArgumentException("Payment method cannot be null or empty");
        }
        this.paymentMethod = paymentMethod;
    }

    /**
     * Method user to getPaymentStatus
     * @return paymentStatus
     */
    public String getPaymentStatus() {
        return paymentStatus;
    }

    /**
     * Method user to setPaymentStatus
     * @Param paymentStatus
     */
    public void setPaymentStatus(String paymentStatus) {
        if (paymentStatus == null || paymentStatus.isEmpty()) {
            throw new IllegalArgumentException("Payment status cannot be null or empty");
        }
        this.paymentStatus = paymentStatus;
    }
}
