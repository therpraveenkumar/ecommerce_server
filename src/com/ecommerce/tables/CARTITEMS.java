package com.ecommerce.tables;

final public class CARTITEMS {
    private CARTITEMS() {
        // Private constructor to prevent instantiation
    }

    /**
     * Constant denoting the table name of this definition.
     */
    public static final String TABLE_NAME = "cartitem";

    /**
     * <p> A unique Id for each cart item.</p>
     * This column is an Primary Key for this Table definition. <br>
     * Data Type of this field is <code>BIGINT</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String CART_ITEM_ID = "cartitem_id";
    public static final int CART_ITEM_ID_INDEX = 1;

    /**
     * <p> The cart Id of the cart item.</p>
     * This column is to store cart Id. <br>
     * Data Type of this field is <code>BIGINT</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String CART_ID = "cart_id";
    public static final int CART_ID_INDEX = 2;

    /**
     * <p> The product Id of the cart item.</p>
     * This column is to store product Id. <br>
     * Data Type of this field is <code>BIGINT</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String PRODUCT_ID = "product_id";
    public static final int PRODUCT_ID_INDEX = 3;

    /**
     * <p> The quantity of the product in the cart item.</p>
     * This column is to store quantity. <br>
     * Data Type of this field is <code>INTEGER</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String QUANTITY = "quantity";
    public static final int QUANTITY_INDEX = 4;

    public static final String CREATED_TIME = "created_time";
    public static final int CREATED_TIME_INDEX = 5;

    public static final String UPDATED_TIME = "updated_time";
    public static final int UPDATED_TIME_INDEX = 6;
}
