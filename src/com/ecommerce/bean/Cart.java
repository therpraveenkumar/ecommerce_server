package com.ecommerce.bean;

public class Cart {
    private long cartId;
    private long clientId;
    private String createdTime;

    /**
     * Method to get the cart ID.
     * @return cartId
     */
    public long getCartId() {
        return cartId;
    }

    /**
     * Method to set the cart ID.
     * @param cartId
     */
    public void setCartId(long cartId) {
        if (cartId < 0) {
            throw new IllegalArgumentException("Cart ID must be a positive number.");
        }
        this.cartId = cartId;
    }

    /**
     * Method to get the client ID associated with the cart.
     * @return clientId
     */
    public long getClientId() {
        return clientId;
    }

    /**
     * Method to set the client ID associated with the cart.
     * @param clientId
     */
    public void setClientId(long clientId) {
        this.clientId = clientId;
    }

    /**
     * Method to get the creation time of the cart.
     * @return createdTime
     */
    public String getCreatedTime() {
        return createdTime;
    }

    /**
     * Method to set the creation time of the cart.
     * @param createdTime
     */
    public void setCreatedTime(String createdTime) {
        this.createdTime = createdTime;
    }
}
