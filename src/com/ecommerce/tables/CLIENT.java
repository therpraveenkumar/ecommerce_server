package com.ecommerce.tables;

import java.security.PublicKey;

public final class CLIENT {
    /**
     * @author praveenkumar raja
     * @version 1.0
     * @since 2025-05-22
     */

    private CLIENT() {
        // Prevent instantiation
    }

    /**
     * Constant denoting the Table Name of this definition.
     */
    public static final String TABLE_NAME = "client";

    /**
     * <p> A unique Id for each client.</p>
     * This column is an Primary Key for this Table definition. <br>
     * Data Type of this field is <code>BIGINT</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String CLIENT_ID = "client_id";

    /**
     * The index position of the column CLIENT_ID in the table.
     * */
    public static final int CLIENT_ID_INDEX = 1;

    /**
     * <p> The name of the client.</p>
     * This column is to store client name. <br>
     * Data Type of this field is <code>VARCHAR</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String NAME = "name";

    /**
     * The index position of the column NAME in the table.
     * */
    public static final int NAME_INDEX = 2;

    /**
     * <p> The email of the client.</p>
     * This column is to store password. <br>
     * Data Type of this field is <code>VARCHAR</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String PASSWORD = "password";

    /**
     * The index position of the column PASSWORD in the table.
     * */
    public static final int PASSWORD_INDEX = 3;

    /**
     * <p> The email of the client.</p>
     * This column is to store email. <br>
     * Data Type of this field is <code>VARCHAR</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String EMAIL = "email";
    /**
     * The index position of the column EMAIL in the table.
     * */
    public static final int EMAIL_INDEX = 4;

    /**
     * <p> The address of the client.</p>
     * This column is to store address. <br>
     * Data Type of this field is <code>VARCHAR</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String ADDRESS = "address";

    /**
     * The index position of the column ADDRESS in the table.
     * */
    public static final int ADDRESS_INDEX = 5;

    /**
     * <p> The phone number of the client.</p>
     * This column is to store phone number. <br>
     * Data Type of this field is <code>VARCHAR</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String PHONE_NUMBER = "phone";
    /**
     * The index position of the column PHONE_NUMBER in the table.
     * */
    public static final int PHONE_NUMBER_INDEX = 6;

    /**
     * <p> The city of the client.</p>
     * This column is to store city. <br>
     * Data Type of this field is <code>VARCHAR</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String CITY = "city";
    /**
     * The index position of the column CITY in the table.
     * */
    public static final int CITY_INDEX = 7;

    /**
     * <p> The state of the client.</p>
     * This column is to store state. <br>
     * Data Type of this field is <code>VARCHAR</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String STATE = "state";
    /**
     * The index position of the column STATE in the table.
     * */
    public static final int STATE_INDEX = 8;

    /**
     * <p> The country of the client.</p>
     * This column is to store country. <br>
     * Data Type of this field is <code>VARCHAR</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String COUNTRY = "country";
    /**
     * The index position of the column COUNTRY in the table.
     * */
    public static final int COUNTRY_INDEX = 9;

    /**
     * <p> The zip code of the client.</p>
     * This column is to store zip code. <br>
     * Data Type of this field is <code>VARCHAR</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String ZIP = "zip";
    /**
     * The index position of the column ZIP in the table.
     * */
    public static final int ZIP_INDEX = 10;

    /**
     * <p> The created time of the client.</p>
     * This column is to store created time. <br>
     * Data Type of this field is <code>DATETIME</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String CREATED_TIME = "created_time";
    /**
     * The index position of the column CREATED_TIME in the table.
     * */
    public static final int CREATED_TIME_INDEX = 11;

    /**
     * <p> The updated time of the client.</p>
     * This column is to store updated time. <br>
     * Data Type of this field is <code>DATETIME</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String UPDATED_TIME = "updated_time";
    /**
     * The index position of the column UPDATED_TIME in the table.
     * */
    public static final int UPDATED_TIME_INDEX = 12;

    /**
     * <p> The type of the client.</p>
     * This column is to store type. <br>
     * Data Type of this field is <code>VARCHAR</code>. <br>
     * This field is non nullable. <br>
     */
    public static final String CLIENT_TYPE = "client_type";
    /**
     * The index position of the column CLIENT_TYPE in the table.
     * */
    public static final int CLIENT_TYPE_INDEX = 13;

    /**
     * <p> The profile picture path of the client.</p>
     * This column is to store profile picture path. <br>
     * Data Type of this field is <code>VARCHAR</code>. <br>
     * This field is nullable. <br>
     */
    public static final String PROFILE_PIC_PATH = "profile_pic_path";
    /**
     * The index position of the column PROFILE_PIC_PATH in the table.
     * */
    public static final int PROFILE_PIC_PATH_INDEX = 14;


}
