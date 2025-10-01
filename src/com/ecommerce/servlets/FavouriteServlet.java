package com.ecommerce.servlets;

import com.as.ecommerce.logging.LoggerHandler;
import com.ecommerce.service.FavouriteService;
import com.ecommerce.util.ECUtil;
import org.json.JSONObject;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletResponse;
import java.util.logging.Logger;

public class FavouriteServlet extends HttpServlet {
    private static final Logger logger = LoggerHandler.getECommerceLogger();

    @Override
    protected void doGet(javax.servlet.http.HttpServletRequest request, javax.servlet.http.HttpServletResponse response)
            throws javax.servlet.ServletException, java.io.IOException {
        Long clientId = request.getParameter("clientId") != null ? Long.parseLong(request.getParameter("clientId")) : null;
        JSONObject jsonResponse = new JSONObject();
        response.setContentType("application/json");
        try {
            if(clientId != null && clientId > 0) {
                response.setStatus(HttpServletResponse.SC_OK);
                response.getWriter().write(FavouriteService.getInstance().getFavouritesByClientId(clientId).toString());
                return;
            } else {
                jsonResponse.put("status", "failure");
                jsonResponse.put("message", "Missing or invalid clientId parameter.");
            }
        } catch (Exception e) {
            logger.severe("Error in fetching favourites: " + e.getMessage());
            jsonResponse.put("status", "failure");
            jsonResponse.put("message", "Error processing request: " + e.getMessage());
        }
        response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        response.getWriter().write(jsonResponse.toString());
    }

    @Override
    protected void doPost(javax.servlet.http.HttpServletRequest request, javax.servlet.http.HttpServletResponse response)
            throws javax.servlet.ServletException, java.io.IOException {
        StringBuilder sb = ECUtil.readRequestBody(request);
        JSONObject favouriteJson = ECUtil.getInstance().convertStringToJSONObject(sb.toString());
        JSONObject jsonResponse = new JSONObject();
        try {
            jsonResponse = FavouriteService.getInstance().addToFavourites(favouriteJson);
        } catch (Exception e) {
            jsonResponse.put("status", "failure");
            jsonResponse.put("message", "Error processing request: " + e.getMessage());
        }
        response.setContentType("application/json");
        response.getWriter().write(jsonResponse.toString());
    }

    @Override
    protected void doDelete(javax.servlet.http.HttpServletRequest request, javax.servlet.http.HttpServletResponse response)
            throws java.io.IOException {
        Long favouriteId = request.getParameter("favouriteId") != null ? Long.parseLong(request.getParameter("favouriteId")) : null;
        JSONObject jsonResponse = new JSONObject();

        try {
            if(favouriteId != null && favouriteId > 0) {
                jsonResponse = FavouriteService.getInstance().removeFromFavourites(favouriteId);
            } else {
                jsonResponse.put("status", "failure");
                jsonResponse.put("message", "Missing or invalid favouriteId parameter.");
            }
        } catch (Exception e) {
            logger.severe("Error in removing from favourites: " + e.getMessage());
            jsonResponse.put("status", "failure");
            jsonResponse.put("message", "Error processing while deleting the favourite product" );
        }
        response.setContentType("application/json");
        response.getWriter().write(jsonResponse.toString());
    }


}
