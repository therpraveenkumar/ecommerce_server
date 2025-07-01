package com.ecommerce.tables;

public final class PRODUCT {
    /**
     * @author praveenkumar raja
     * @version 1.0
     * @since 2025-05-22
     */

    private PRODUCT() {
        // Prevent instantiation
    }

    /**
     * Constant denoting the Table Name of this definition.
     */
    public static final String TABLE_NAME = "PRODUCT";

    /**
     * <p> A unique Id for each product.</p>
     * This column is an Primary Key for this Table definition. <br>
     * Data Type of this field is <code>BIGINT</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String PRODUCT_ID = "PRODUCT_ID";

    /**
     * The index position of the column PRODUCT_ID in the table.
     */
    public static final int PRODUCT_ID_INDEX = 0;

    /**
     * <p> The name of the product.</p>
     * This column is to store product name. <br>
     * Data Type of this field is <code>VARCHAR</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String NAME = "NAME";

    /**
     * The index position of the column NAME in the table.
     */
    public static final int NAME_INDEX = 1;

    /**
     * <p> The description of the product.</p>
     * This column is to store product description. <br>
     * Data Type of this field is <code>VARCHAR</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String DESCRIPTION = "DESCRIPTION";

    /**
     * The index position of the column DESCRIPTION in the table.
     */
    public static final int DESCRIPTION_INDEX = 2;

    /**
     * <p> The price of the product.</p>
     * This column is to store product price. <br>
     * Data Type of this field is <code>DOUBLE</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String PRICE = "PRICE";

    /**
     * The index position of the column PRICE in the table.
     */
    public static final int PRICE_INDEX = 3;

    /**
     * <p> The quantity of the product.</p>
     * This column is to store product quantity. <br>
     * Data Type of this field is <code>INTEGER</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String QUANTITY = "QUANTITY";

    /**
     * The index position of the column QUANTITY in the table.
     */
    public static final int QUANTITY_INDEX = 4;

    /**
     * <p> The created date of the product.</p>
     * This column is to store product created date. <br>
     * Data Type of this field is <code>DATETIME</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String CREATED_TIME = "CREATED_TIME";

    /**
     * The index position of the column CREATED_TIME in the table.
     */
    public static final int CREATED_TIME_INDEX = 5;

    /**
     * <p> The updated date of the product.</p>
     * This column is to store product updated date. <br>
     * Data Type of this field is <code>DATETIME</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String UPDATED_TIME = "UPDATED_TIME";

    /**
     * The index position of the column UPDATED_TIME in the table.
     */
    public static final int UPDATED_TIME_INDEX = 6;

    /**
     * <p> The column is to store category</p>
     * This column is to store product category. <br>
     * Data Type of this field is <code>VARCHAR</code>. <br>
     **/
    public static final String CATEGORY = "CATEGORY";

    /**
     * The index position of the column CATEGORY in the table.
     */
    public static final int CATEGORY_INDEX = 7;

    /**
     * <p>The column is to Store branch id</p>
     * This column is to store product store branch id. <br>
     * Data Type of this field is <code>INTEGER</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String STORE_BRANCH_ID = "branch_id";

    /**
     * The index position of the column STORE_BRANCH_ID in the table.
     */
    public static final int STORE_BRANCH_ID_INDEX = 8;
}
