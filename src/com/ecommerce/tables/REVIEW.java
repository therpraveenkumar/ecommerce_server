package com.ecommerce.tables;

public final class REVIEW {
    /**
     * @author praveenkumar raja
     * @version 1.0
     * @since 2025-05-22
     * */

    private REVIEW() {
        // Private constructor to prevent instantiation
    }

    /**
     * Constant denoting the table name of this definition.
     * */
    public static final String TABLE_NAME = "review";

    /**
     * <p> A unique Id for each review.</p>
     * This column is an Primary Key for this Table definition. <br>
     * Data Type of this field is <code>BIGINT</code>. <br>
     * This field is non nullable. <br>
     * */
    public static final String COMMENT_ID = "review_id";
    /**
     * The index position of the column COMMENT_ID in the table.
     * */
    public static final int REVIEW_ID_INDEX = 1;

    /**
     * <p> The product Id of the comment.</p>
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
     * <p> The client Id of the comment.</p>
     * This column is to store client Id. <br>
     * Data Type of this field is <code>BIGINT</code>. <br>
     * This field is non nullable. <br>
     * */
    public static final String CLIENT_ID = "client_id";

    /**
     * The index position of the column CLIENT_ID in the table.
     * */
    public static final int CLIENT_ID_INDEX = 3;

    public static final String RATING = "rating";

    public static final int RATING_INDEX = 4;

    /**
     * <p> The comment of the comment.</p>
     * This column is to store comment. <br>
     * Data Type of this field is <code>VARCHAR</code>. <br>
     * This field is non nullable. <br>
     * */
    public static final String COMMENT = "comment";

    /**
     * The index position of the column COMMENT in the table.
     * */
    public static final int COMMENT_INDEX = 5;

    /**
     * <p> The created at of the comment.</p>
     * This column is to store created at. <br>
     * Data Type of this field is <code>DATETIME</code>. <br>
     * This field is non nullable. <br>
     * */
    public static final String CREATED_AT = "created_at";

    /**
     * The index position of the column CREATED_AT in the table.
     * */
    public static final int CREATED_AT_INDEX = 6;

    /**
     * <p> The updated at of the comment.</p>
     * This column is to store updated at. <br>
     * Data Type of this field is <code>DATETIME</code>. <br>
     * This field is non nullable. <br>
     * */
    public static final String UPDATED_AT = "updated_at";

    /**
     * The index position of the column UPDATED_AT in the table.
     * */
    public static final int UPDATED_AT_INDEX = 7;

}
