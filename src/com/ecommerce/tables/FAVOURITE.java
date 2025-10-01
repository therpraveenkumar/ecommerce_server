/**
 * @author praveenkumar raja
 * @version 1.0
 * @since 2025-05-22
 */
package com.ecommerce.tables;

/**
 * This class holds the table definition for the 'favourite' table in the database.
 * It contains constants for the table name and its columns, along with their index positions.
 * This class is not meant to be instantiated.
 */
public class FAVOURITE {


    private FAVOURITE() {
        // Prevent instantiation
    }

    /**
     * Constant denoting the Table Name of this definition.
     */
    public static final String TABLE_NAME = "favourite";

    /**
     * <p> A unique Id for each favourite entry.</p>
     * This column is an Primary Key for this Table definition. <br>
     * Data Type of this field is <code>BIGINT</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String FAVOURITE_ID = "favourite_id";

    /**
     * The index position of the column FAVOURITE_ID in the table.
     * */
    public static final int FAVOURITE_ID_INDEX = 1;

    /**
     * <p> The client Id who marked the product as favourite.</p>
     * This column is to store client id. <br>
     * Data Type of this field is <code>BIGINT</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String CLIENT_ID = "client_id";

    /**
     * The index position of the column CLIENT_ID in the table.
     * */
    public static final int CLIENT_ID_INDEX = 2;

    /**
     * <p> The product Id which is marked as favourite.</p>
     * This column is to store product id. <br>
     * Data Type of this field is <code>BIGINT</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String PRODUCT_ID = "product_id";

    /**
     * The index position of the column PRODUCT_ID in the table.
     * */
    public static final int PRODUCT_ID_INDEX = 3;
}
