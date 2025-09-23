package com.ecommerce.bean;

public class ProductImage {
    private long productImageId;
    private int productId;
    private String imagePath;

    public long getProductImageId() {
        return productImageId;
    }
    public void setProductImageId(long productImageId) {
        this.productImageId = productImageId;
    }
    public int getProductId() {
        return productId;
    }
    public void setProductId(int productId) {
        this.productId = productId;
    }
    public String getImagePath() {
        return imagePath;
    }
    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }
}
