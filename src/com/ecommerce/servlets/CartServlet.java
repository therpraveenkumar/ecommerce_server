/**
 * @author praveenkumar raja
 * @version 1.0
 * @since 2025-05-22
 */
package com.ecommerce.servlets;

import com.as.ecommerce.logging.LoggerHandler;
import com.ecommerce.service.CartItemService;
import com.ecommerce.service.CartService;
import com.ecommerce.util.ECUtil;
import org.json.JSONObject;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.logging.Logger;

public class CartServlet extends HttpServlet {
    private static final Logger logger = LoggerHandler.getECommerceLogger();

    /**
     * Handles the HTTP GET method.
     * @param request The HttpServletRequest object that contains the request the client made of the servlet.
     * @param response The HttpServletResponse object that contains the response the servlet returns to the client.
     * @throws ServletException If an error occurs during servlet processing.
     * @throws IOException If an input or output error is detected when the servlet handles the GET request.
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String pathInfo = request.getPathInfo();
        String clientIdParam = request.getParameter("clientId");
        String clientEmail = request.getParameter("email");
        long cartId = -1;
        JSONObject cartData;
        try {

            if (pathInfo != null && pathInfo.length() > 1 && clientIdParam == null) {
                cartId = Long.parseLong(pathInfo.substring(1));
                cartData = CartService.getInstance().getCartByCartId(cartId);
            } else if (clientIdParam != null) {
                cartId = Long.parseLong(clientIdParam);
                cartData = CartService.getInstance().getCartByClientId(cartId);
            } else if (clientEmail != null && !clientEmail.isEmpty()) {
                JSONObject clientData = new JSONObject().put("email", clientEmail);
                cartData = CartService.getInstance().readCartItemHandler(clientData);
            } else {
                cartData = CartService.getInstance().GetAllCarts();
            }
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().println("{\"status\":\"failed\",\"message\": \"Invalid ID.\"}");
            return;
        }

        PrintWriter out = response.getWriter();
        response.setContentType("application/json");
        if (cartData != null) {
            out.println(cartData.toString());
            response.setStatus(HttpServletResponse.SC_OK);
        } else {
            out.println("{\"status\":\"failed\",\"message\": \"No cart found.\"}");
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
        }

    }

    /**
     * Handles the HTTP POST method.
     * @param request The HttpServletRequest object that contains the request the client made of the servlet.
     * @param response The HttpServletResponse object that contains the response the servlet returns to the client.
     * @throws ServletException If an error occurs during servlet processing.
     * @throws IOException If an input or output error is detected when the servlet handles the POST request.
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        StringBuilder sb = ECUtil.readRequestBody(request);
        JSONObject clientData = ECUtil.getInstance().convertStringToJSONObject(sb.toString());

        PrintWriter out = response.getWriter();
        response.setContentType("application/json");

        long cartId = CartService.getInstance().addCart(clientData);
        if (cartId >= 0) {
            out.println("{\"status\":\"success\",\"message\": \"cart created successfully.\", \"cartId\": " + cartId + "}");
            response.setStatus(HttpServletResponse.SC_CREATED);
        } else {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.println("{\"status\":\"failed\",\"message\": \"Failed to create cart.\"}");
        }
    }

    /**
     * Handles the HTTP DELETE method.
     * @param request The HttpServletRequest object that contains the request the client made of the servlet.
     * @param response The HttpServletResponse object that contains the response the servlet returns to the client.
     * @throws ServletException If an error occurs during servlet processing.
     * @throws IOException If an input or output error is detected when the servlet handles the DELETE request.
     */
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String pathInfo = request.getPathInfo();
        long cartId = -1;
        if (pathInfo != null && pathInfo.length() > 1) {
            try {
                cartId = Long.parseLong(pathInfo.substring(1));
                boolean isDeleted = CartService.getInstance().deleteCartById(cartId);
                PrintWriter out = response.getWriter();
                response.setContentType("application/json");
                if (isDeleted) {
                    out.println("{\"status\":\"success\",\"message\": \"Cart deleted successfully.\"}");
                    response.setStatus(HttpServletResponse.SC_OK);
                }
            } catch (NumberFormatException e) {
                logger.severe("Invalid cart ID format: " + e.getMessage());
            }
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().println("{\"status\":\"failed\",\"message\": \"Invalid cart ID.\"}");
        }
    }
}
