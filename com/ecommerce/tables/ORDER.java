package com.ecommerce.tables;

public final class ORDER {
    /**
     * @author praveenkumar raja
     * @version 1.0
     * @since 2025-05-22
     * */

    private ORDER() {
        // Private constructor to prevent instantiation
    }

    /**
     * Constant denoting the table name of this definition.
     * */
    public static final String TABLE_NAME = "order";

    /**
     * <p> A unique Id for each order.</p>
     * This column is an Primary Key for this Table definition. <br>
     * Data Type of this field is <code>BIGINT</code>. <br>
     * This field is non nullable. <br>
     * */
    public static final String ORDER_ID = "order_id";

    /**
     * The index position of the column ORDER_ID in the table.
     * */
    public static final int ORDER_ID_INDEX = 0;

    /**
     * <p> The client Id of the order.</p>
     * This column is to store client Id. <br>
     * Data Type of this field is <code>BIGINT</code>. <br>
     * This field is non nullable. <br>
     * */
    public static final String CLIENT_ID = "client_id";

    /**
     * The index position of the column CLIENT_ID in the table.
     * */
    public static final int CLIENT_ID_INDEX = 1;

    /**
     * <p> The status of the order</p>
     * This column is to store order status. <br>
     * Data Type of this field is <code>VARCHAR</code>. <br>
     * */
    public static final String STATUS = "order_status";

    /**
     * The index position of the column STATUS in the table.
     * */
    public static final int STATUS_INDEX = 2;

    /**
     * <p> The total amount of the order</p>
     * This column is to store order amount. <br>
     * Data Type of this field is <code>DECIMAL</code>. <br>
     * */
    public static final String TOTAL_AMOUNT = "total_amount";

    /**
     * The index position of the column TOTAL_AMOUNT in the table.
     * */
    public static final int TOTAL_AMOUNT_INDEX = 3;

    /**
     * <p> The payment method of the order</p>
     * This column is to store payment method. <br>
     * Data Type of this field is <code>BIGINT</code>. <br>
     * */
    public static final String PAYMENT_METHOD = "payment_method";

    /**
     * The index position of the column PAYMENT_METHOD in the table.
     * */
    public static final int PAYMENT_METHOD_INDEX = 4;

    /**
     * <p> The payment status of the order</p>
     * This column is to store payment status. <br>
     * Data Type of this field is <code>BIGINT</code>. <br>
     */
    public static final String PAYMENT_STATUS = "payment_status";

    /**
     * The index position of the column PAYMENT_STATUS in the table.
     * */
    public static final int PAYMENT_STATUS_INDEX = 5;


    /**
     * <p> The created at of the order</p>
     * This column is to store created at. <br>
     * Data Type of this field is <code>DATETIME</code>. <br>
     * This field is non nullable. <br>
     * */
    public static final String CREATED_AT = "created_time";

    /**
     * The index position of the column CREATED_AT in the table.
     * */
    public static final int CREATED_AT_INDEX = 6;

    /**
     * <p> The updated at of the order</p>
     * This column is to store updated at. <br>
     * Data Type of this field is <code>DATETIME</code>. <br>
     * This field is non nullable. <br>
     * */
    public static final String UPDATED_AT = "updated_time";

    /**
     * The index position of the column UPDATED_AT in the table.
     * */
    public static final int UPDATED_AT_INDEX = 7;

}
