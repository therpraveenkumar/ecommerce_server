/**
 * @author praveenkumar raja
 */
package com.ecommerce.dao;

import com.adventnet.ds.query.*;
import com.adventnet.persistence.DataAccess;
import com.adventnet.persistence.DataObject;
import com.adventnet.persistence.Persistence;
import com.adventnet.persistence.Row;
import com.as.ecommerce.logging.LoggerHandler;
import com.ecommerce.bean.Favourite;
import com.ecommerce.server.persistence.PersistenceAPIImpl;
import com.ecommerce.tables.FAVOURITE;

import java.util.logging.Logger;

public class FavouriteDaoImpl implements FavouriteDao {
    private static Logger logger = LoggerHandler.getECommerceLogger();
    private Persistence persistence;

    public static FavouriteDaoImpl getInstance() {
        FavouriteDaoImpl favouriteDao = new FavouriteDaoImpl();
        favouriteDao.persistence = PersistenceAPIImpl.getInstance().getPersistence();
        return favouriteDao;
    }

    @Override
    public DataObject getFavourites(Criteria criteria) {
        try {
            SelectQuery selectQuery = new SelectQueryImpl(Table.getTable(FAVOURITE.TABLE_NAME));
            selectQuery.addSelectColumn(new Column(FAVOURITE.TABLE_NAME, "*"));
            if(criteria != null) {
                selectQuery.setCriteria(criteria);
            }
            return persistence.get(selectQuery);
        } catch (Exception e) {
            logger.severe("Error in fetching favourites: " + e.getMessage());
        }
        return null;
    }

    @Override
    public long addToFavourites(Favourite favourite) {
        try{
            Criteria criteria = new Criteria(new Column(FAVOURITE.TABLE_NAME, FAVOURITE.CLIENT_ID), favourite.getClientId(), QueryConstants.EQUAL)
                    .and(new Criteria(new Column(FAVOURITE.TABLE_NAME, FAVOURITE.PRODUCT_ID), favourite.getProductId(), QueryConstants.EQUAL));
            DataObject dataObject = getFavourites(criteria);
            if(dataObject == null || dataObject.isEmpty()) {
                dataObject = DataAccess.constructDataObject();
                Row row= new Row(FAVOURITE.TABLE_NAME);
                row.set(FAVOURITE.CLIENT_ID, favourite.getClientId());
                row.set(FAVOURITE.PRODUCT_ID, favourite.getProductId());
                dataObject.addRow(row);
                dataObject = persistence.add(dataObject);
            }
            return (long) dataObject.getFirstRow(FAVOURITE.TABLE_NAME).get(FAVOURITE.FAVOURITE_ID);
        }catch (Exception e){
            logger.severe("Error in adding to favourites: " + e.getMessage());
        }
        return -1;
    }

    @Override
    public boolean removeFromFavourites(Favourite favourite) {
        try {
            DeleteQuery deleteQuery = new DeleteQueryImpl(FAVOURITE.TABLE_NAME);
            deleteQuery.setCriteria(new Criteria(new Column(FAVOURITE.TABLE_NAME, FAVOURITE.FAVOURITE_ID), favourite.getFavouriteId(), QueryConstants.EQUAL));
            persistence.delete(deleteQuery);
            return true;
        }
        catch (Exception e) {
            logger.severe("Error in removing from favourites: " + e.getMessage());
        }
        return false;
    }
}
