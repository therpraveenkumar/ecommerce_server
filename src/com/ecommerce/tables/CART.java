/**
 * @author praveenkumar raja
 * @version 1.0
 * @since 2025-05-22
 */
package com.ecommerce.tables;

final public class CART {

    private CART() {
        // Private constructor to prevent instantiation
    }

    /**
     * Constant denoting the table name of this definition.
     */
    public static final String TABLE_NAME = "cart";

    /**
     * <p> A unique Id for each cart item.</p>
     * This column is an Primary Key for this Table definition. <br>
     * Data Type of this field is <code>BIGINT</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String CART_ID = "cart_id";
    public static final int CART_ID_INDEX = 1;

    /**
     * <p> The client Id of the cart item.</p>
     * This column is to store client Id. <br>
     * Data Type of this field is <code>BIGINT</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String CLIENT_ID = "client_id";
    public static final int CLIENT_ID_INDEX = 2;

    /**
     * <p> The created time of the cart record</p>
     * This column is to store the time when the cart was created. <br>
     * Data Type of this field is <code>DATETIME</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String CREATED_TIME = "created_time";
    public static final int CREATED_TIME_INDEX = 3;
}
