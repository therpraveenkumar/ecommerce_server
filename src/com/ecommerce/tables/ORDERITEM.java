package com.ecommerce.tables;

public final class ORDERITEM {
    /**
     * @author praveenkumar raja
     * @version 1.0
     * @since 2025-05-22
     * */

    private ORDERITEM() {
        // Private constructor to prevent instantiation
    }

    /**
     * Constant denoting the table name of this definition.
     * */
    public static final String TABLE_NAME = "orderitem";

    /**
     * <p> A unique Id for each order item.</p>
     * This column is an Primary Key for this Table definition. <br>
     * Data Type of this field is <code>BIGINT</code>. <br>
     * This field is non nullable. <br>
     * */
    public static final String ORDER_ITEM_ID = "order_item_id";
    /**
     * The index position of the column ORDER_ITEM_ID in the table.
     * */
    public static final int ORDER_ITEM_ID_INDEX = 0;

    /**
     * <p> The order Id of the order item.</p>
     * This column is to store order Id. <br>
     * Data Type of this field is <code>BIGINT</code>. <br>
     * This field is non nullable. <br>
     * */
    public static final String ORDER_ID = "order_id";
    /**
     * The index position of the column ORDER_ID in the table.
     * */
    public static final int ORDER_ID_INDEX = 1;

    /**
     * <p> The product Id of the order item.</p>
     * This column is to store product Id. <br>
     * Data Type of this field is <code>BIGINT</code>. <br>
     * This field is non nullable. <br>
     * */
    public static final String PRODUCT_ID = "product_id";
    /**
     * The index position of the column PRODUCT_ID in the table.
     * */
    public static final int PRODUCT_ID_INDEX = 2;

    /**
     * <p> The quantity of the order item.</p>
     * This column is to store quantity. <br>
     * Data Type of this field is <code>INT</code>. <br>
     * This field is non nullable. <br>
     * */
    public static final String QUANTITY = "quantity";

    /**
     * The index position of the column QUANTITY in the table.
     * */
    public static final int QUANTITY_INDEX = 3;

    /**
     * <p> The price of the order item.</p>
     * This column is to store price. <br>
     * Data Type of this field is <code>DECIMAL</code>. <br>
     * This field is non nullable. <br>
     * */
    public static final String PRICE = "price";

    /**
     * The index position of the column PRICE in the table.
     * */
    public static final int PRICE_INDEX = 4;

    /**
     * <p> The created at of the order item.</p>
     * This column is to store created at. <br>
     * Data Type of this field is <code>DATETIME</code>. <br>
     * This field is non nullable. <br>
     * */
    public static final String CREATED_TIME = "created_time";

    /**
     * The index position of the column CREATED_TIME in the table.
     * */
    public static final int CREATED_TIME_INDEX = 5;

    /**
     * <p> The updated at of the order item.</p>
     * This column is to store updated at. <br>
     * Data Type of this field is <code>DATETIME</code>. <br>
     * This field is non nullable. <br>
     * */
    public static final String UPDATED_TIME = "updated_time";

    /**
     * The index position of the column UPDATED_TIME in the table.
     * */
    public static final int UPDATED_TIME_INDEX = 6;
}
