package com.ecommerce.service;

import com.ecommerce.bean.ProductImage;
import com.ecommerce.dao.ProductImagesDao;

import java.util.List;

public class ProductImageService {
    private ProductImageService() {
        // Private constructor to prevent instantiation
    }
    public static ProductImageService getInstance() {
        return new ProductImageService();
    }

    public boolean addProductImages(List<String> productImages,int productId) {
        List<ProductImage> PIImageObject = convertStringToProductImage(productImages, productId);
        return ProductImagesDao.getInstance().addProductImages(PIImageObject);
    }

    public static List<ProductImage> convertStringToProductImage(List<String> imagePaths,int productId) {
        List<ProductImage> productImages = new java.util.ArrayList<>();
        for(String imagePath : imagePaths) {
            ProductImage productImage = new ProductImage();
            productImage.setImagePath(imagePath);
            productImage.setProductId(productId);
            productImages.add(productImage);
        }
        return productImages;
    }

}
