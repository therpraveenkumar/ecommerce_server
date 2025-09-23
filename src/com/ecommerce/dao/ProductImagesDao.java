package com.ecommerce.dao;

import com.adventnet.persistence.DataAccess;
import com.adventnet.persistence.DataObject;
import com.adventnet.persistence.Row;
import com.as.ecommerce.logging.LoggerHandler;
import com.ecommerce.bean.ProductImage;
import com.ecommerce.server.persistence.PersistenceAPIImpl;
import com.ecommerce.tables.CLIENT;
import com.ecommerce.tables.PRODUCT_IMAGE;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.logging.Level;

public class ProductImagesDao {
    private static final java.util.logging.Logger LOGGER = LoggerHandler.getECommerceLogger();
    private ProductImagesDao() {
        // Private constructor to prevent instantiation
    }

    /**
     * Method to get an instance of ProductImagesDao.
     * @return ProductImagesDao instance
     */
    public static ProductImagesDao getInstance() {
        return new ProductImagesDao();
    }

    public boolean addProductImages(List<ProductImage> productImages){
        boolean isAdded = false;
        try {
            DataObject dataObject = DataAccess.constructDataObject();
            for(ProductImage productImage : productImages) {
                Row row = new Row(PRODUCT_IMAGE.TABLE_NAME);
                row.set(PRODUCT_IMAGE.PRODUCT_ID, productImage.getProductId());
                row.set(PRODUCT_IMAGE.IMAGE_PATH, productImage.getImagePath());
                dataObject.addRow(row);
            }
            // Insert the row into the database.
            PersistenceAPIImpl.getInstance().getPersistence().add(dataObject);
            LOGGER.log(Level.INFO, "product images added successfully");
            isAdded = true;
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error while adding product images to the database", e);
        }
        return isAdded;
    }
}
