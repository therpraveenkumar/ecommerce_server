package com.ecommerce.service;

import com.ecommerce.bean.Client;
import com.ecommerce.bean.Favourite;
import com.ecommerce.dao.FavouriteDaoImpl;
import com.ecommerce.dao.ProductDao;
import com.ecommerce.tables.FAVOURITE;
import org.json.JSONArray;
import org.json.JSONObject;

public class FavouriteService {
    public static FavouriteService getInstance() {
        return new FavouriteService();
    }
    public JSONObject addToFavourites(JSONObject favData) {
        Favourite favourite = new Favourite();
        favourite.setClientId(favData.optLong(FAVOURITE.CLIENT_ID));
        favourite.setProductId(favData.optLong(FAVOURITE.PRODUCT_ID));
        // Call DAO to add to favourites
        long favouriteId = FavouriteDaoImpl.getInstance().addToFavourites(favourite);
        JSONObject response = new JSONObject();
        if(favouriteId>0) {
            response.put("status", "success");
            response.put(FAVOURITE.FAVOURITE_ID,favouriteId);
            response.put("message", "Added to favourites successfully.");
        } else {
            response.put("status", "failure");
            response.put("message", "Failed to add to favourites.");
        }
        return response;
    }

    public JSONObject removeFromFavourites(Long favouriteId) {
        Favourite favourite = new Favourite();
        favourite.setFavouriteId(favouriteId);
        // Call DAO to remove from favourites
        boolean isRemoved = FavouriteDaoImpl.getInstance().removeFromFavourites(favourite);
        JSONObject response = new JSONObject();
        if(isRemoved) {
            response.put("status", "success");
            response.put("message", "Removed from favourites successfully.");
        } else {
            response.put("status", "failure");
            response.put("message", "Failed to remove from favourites.");
        }
        return response;
    }

    public JSONArray getFavouritesByClientId(Long clientId) {
        Client client = new Client();
        client.setId(clientId);
        return ProductDao.getInstance().getFavouriteProductByClientId(client);
    }
}
