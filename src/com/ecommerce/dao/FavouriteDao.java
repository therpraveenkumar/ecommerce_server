package com.ecommerce.dao;

import com.adventnet.ds.query.Criteria;
import com.adventnet.persistence.DataObject;
import com.ecommerce.bean.Favourite;

public interface FavouriteDao {
    DataObject getFavouritesByClientId(Criteria criteria);
    boolean addToFavourites(Favourite favourite);
    boolean removeFromFavourites(Favourite favourite);
}
