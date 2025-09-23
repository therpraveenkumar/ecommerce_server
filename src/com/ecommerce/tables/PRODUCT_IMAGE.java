package com.ecommerce.tables;

final public class PRODUCT_IMAGE {
    private PRODUCT_IMAGE() {
        // Private constructor to prevent instantiation
    }

    public static final String TABLE_NAME = "product_images"; // No I18N
    public static final String PRODUCT_IMAGE_ID = "product_image_id"; // No I18N
    public static final int PRODUCT_IMAGE_ID_IDX = 1;
    public static final String PRODUCT_ID = "product_id"; // No I18N
    public static final int PRODUCT_ID_IDX = 2;
    public static final String IMAGE_PATH = "file_path"; // No I18N
    public static final int IMAGE_PATH_IDX = 3;
}
