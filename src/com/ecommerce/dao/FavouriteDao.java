package com.ecommerce.dao;

import com.adventnet.ds.query.Criteria;
import com.adventnet.persistence.DataObject;
import com.ecommerce.bean.Favourite;

public interface FavouriteDao {
    DataObject getFavourites(Criteria criteria);
    long addToFavourites(Favourite favourite);
    boolean removeFromFavourites(Favourite favourite);
}
