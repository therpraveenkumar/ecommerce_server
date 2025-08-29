/**
 * @author praveenkumar raja
 * @version 1.0
 * @since 2025-05-22
 * */
package com.ecommerce.servlets;

import com.as.ecommerce.logging.LoggerHandler;
import com.ecommerce.service.CartItemService;
import org.json.JSONArray;
import org.json.JSONObject;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.ecommerce.util.ECUtil;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.logging.Logger;

public class CartItemServlet extends HttpServlet {
    private static final Logger logger = LoggerHandler.getECommerceLogger();

    /** Handles the HTTP GET method to retrieve cart items by client email.
        * @param request The HttpServletRequest object that contains the request the client made of the servlet.
        * @param response The HttpServletResponse object that contains the response the servlet returns to the client.
        * @throws IOException If an input or output error is detected when the servlet handles the GET request.
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String clientEmail = request.getParameter("email");
        JSONArray cartItemData = null;

        if(clientEmail!=null && !clientEmail.isEmpty()){
            cartItemData = CartItemService.getInstance().getCartItemByEmail(new JSONObject().put("email",clientEmail));
        }

        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        if(cartItemData == null) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            out.println("{\"status\":\"failed\",\"message\": \"No cart item found.\"}");
        }else {

            out.print(cartItemData);
            response.setStatus(HttpServletResponse.SC_OK);
        }

    }

    /**
     * Handles the HTTP POST method to add a cart item.
     * @param request The HttpServletRequest object that contains the request the client made of the servlet.
     * @param response The HttpServletResponse object that contains the response the servlet returns to the client.
     * @throws IOException If an input or output error is detected when the servlet handles the POST request.
     */
   protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
       logger.info("Received request to add cart item: ");
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        StringBuilder sb = ECUtil.readRequestBody(request);
        JSONObject cartJsonObject = ECUtil.getInstance().convertStringToJSONObject(sb.toString());
        logger.info("Received request to add cart item: " + cartJsonObject);
       JSONObject responseJson = CartItemService.getInstance().addCartItemWorkFlow(cartJsonObject);
        if(responseJson.get("status").equals("success")) {
            logger.info("Cart item added successfully: " + responseJson);
            response.setStatus(HttpServletResponse.SC_OK);
            out.println(responseJson);
        } else {
            logger.warning("Failed to add cart item: " + responseJson);
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.println("{\"status\":\"failed\",\"message\": \"Failed to add cart item.\"}");
        }
    }

    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws IOException {
        logger.info("Received request to delete cart item: ");
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        String pathInfo = request.getPathInfo();

        if(pathInfo == null || pathInfo.equals("/")) {
            logger.warning("No cart item ID provided for deletion.");
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.println("{\"status\":\"failed\",\"message\": \"Cart item ID is required for deletion.\"}");
            return;
        }
        long cartItemId = Long.parseLong(pathInfo.substring(1)); // Extracting cart item ID from the path
        JSONObject responseJson = CartItemService.getInstance().deleteCartItem(cartItemId);
        out.println(responseJson);
        if(responseJson.get("status").equals("success")) {
            response.setStatus(HttpServletResponse.SC_OK);
        } else {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
    }

    protected void doPut(HttpServletRequest request, HttpServletResponse response) throws IOException {
        logger.info("Received request to update cart item: ");
        response.setContentType("application/json");
        String pathInfo = request.getPathInfo();
        if(pathInfo == null || pathInfo.equals("/")) {
            logger.warning("No cart item ID provided for update.");
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            PrintWriter out = response.getWriter();
            out.println("{\"status\":\"failed\",\"message\": \"Cart item ID is required for update.\"}");
            return;
        }
        long cartItemId = Long.parseLong(pathInfo.substring(1)); // Extracting cart item ID from the path
        PrintWriter out = response.getWriter();
        StringBuilder sb = ECUtil.readRequestBody(request);
        JSONObject cartItemJson = ECUtil.getInstance().convertStringToJSONObject(sb.toString());
        cartItemJson.put("cartItemId", cartItemId); // Adding cart item ID to the JSON object
        logger.info("Received request to update cart item: " + cartItemJson);
        JSONObject responseJson = CartItemService.getInstance().updateCartItem(cartItemJson);
        out.println(responseJson);
        if(responseJson.get("status").equals("success")) {
            response.setStatus(HttpServletResponse.SC_OK);
        } else {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
    }
}
