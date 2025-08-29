package com.ecommerce.bean;

public class CartItem {
    private long cartItemId;
    private long cartId;
    private long productId;
    private int quantity;
    private double price;
    private String createdTime;
    private String updatedTime;

    /**
     * Method to get the cart item ID.
     * @return cartItemId
     */
    public long getCartItemId() {
        return cartItemId;
    }

    /**
     * Method to set the cart item ID.
     *
     * @param cartItemId
     * @return
     */
    public void setCartItemId(long cartItemId) {
        if(cartItemId < 0) {
            throw new IllegalArgumentException("Cart Item ID must be a positive number.");
        }
        this.cartItemId = cartItemId;
    }

    /**
     * Method to get the cart ID associated with the cart item.
     * @return cartId
     */
    public long getCartId() {
        return cartId;
    }

    /**
     * Method to set the cart ID associated with the cart item.
     * @param cartId
     */
    public void setCartId(long cartId) {
        this.cartId = cartId;
    }

    /**
     * Method to get the product ID associated with the cart item.
     * @return productId
     */
    public long getProductId() {
        return productId;
    }

    /**
     * Method to set the product ID associated with the cart item.
     * @param productId
     */
    public void setProductId(long productId) {
        this.productId = productId;
    }

    /**
     * Method to get the quantity of the product in the cart item.
     * @return quantity
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Method to set the quantity of the product in the cart item.
     * @param quantity
     */
    public void setQuantity(int quantity) {
        if(quantity < 0) {
            throw new IllegalArgumentException("Quantity must be a non-negative integer.");
        }
        this.quantity = quantity;
    }

    /**
     * Method to get the price of the product in the cart item.
     * @return price
     */
    public double getPrice() {
        return price;
    }

    /**
     * Method to set the price of the product in the cart item.
     * @param price
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Method to get the creation time of the cart item.
     * @return createdTime
     */
    public String getCreatedTime() {
        return createdTime;
    }

    /**
     * Method to set the creation time of the cart item.
     * @param createdTime
     */
    public void setCreatedTime(String createdTime) {
        this.createdTime = createdTime;
    }

    /**
     * Method to get the last updated time of the cart item.
     * @return updatedTime
     */
    public String getUpdatedTime() {
        return updatedTime;
    }

    /**
     * Method to set the last updated time of the cart item.
     * @param updatedTime
     */
    public void setUpdatedTime(String updatedTime) {
        this.updatedTime = updatedTime;
    }
}
