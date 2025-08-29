package com.ecommerce.tables;

public final class BRANCH {
    /**
     * @author praveenkumar raja
     * @version 1.0
     * @since 2025-05-22
     */


    private BRANCH() {
        // Prevent instantiation
    }

    /**
     * Constant denoting the Table Name of this definition.
     */
    public static final String TABLE_NAME = "branch";

    /**
     * <p> A unique Id for each branch.</p>
     * This column is an Primary Key for this Table definition. <br>
     * Data Type of this field is <code>BIGINT</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String BRANCH_ID = "branch_id";

    /**
     * The index position of the column BRANCH_ID in the table.
     */
    public static final int BRANCH_ID_INDEX = 0;

    /**
     * <p> The name of the branch.</p>
     * This column is to store branch name. <br>
     * Data Type of this field is <code>VARCHAR</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String BRANCH_NAME = "name";

    /**
     * The index position of the column BRANCH_NAME in the table.
     */
    public static final int BRANCH_NAME_INDEX = 1;

    /**
     * <p> The description of the branch.</p>
     * This column is to store branch description. <br>
     * Data Type of this field is <code>VARCHAR</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String DESCRIPTION = "description";

    /**
     * The index position of the column DESCRIPTION in the table.
     */
    public static final int DESCRIPTION_INDEX = 2;

    /**
     * <p> The client id of the branch.</p>
     * This column is to store client id. <br>
     * Data Type of this field is <code>BIGINT</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String CLIENT_ID = CLIENT.CLIENT_ID;

    /**
     * The index position of the column CLIENT_ID in the table.
     */
    public static final int CLIENT_ID_INDEX = 3;

    /**
     * <p> The column is to store created time</p>
     * This column is to store created time. <br>
     * Data Type of this field is <code>DATETIME</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String CREATED_TIME = "created_time";

    /**
     * The index position of the column CREATED_TIME in the table.
     */
    public static final int CREATED_TIME_INDEX = 4;

    /**
     * <p> The column is to store updated time</p>
     * This column is to store updated time. <br>
     * Data Type of this field is <code>DATETIME</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String UPDATED_TIME = "updated_time";

    /**
     * The index position of the column UPDATED_TIME in the table.
     */
    public static final int UPDATED_TIME_INDEX = 5;

}
