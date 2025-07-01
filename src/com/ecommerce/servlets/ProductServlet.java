package com.ecommerce.servlets;

import com.ecommerce.util.ECUtil;
import org.json.JSONObject;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.logging.Logger;

public class ProductServlet extends HttpServlet {
    private static final Logger logger = Logger.getLogger("ECommerce");

    /**
     * Method to handle GET request for products
     * @param request {@linkplain HttpServletRequest}, response {@linkplain HttpServletResponse}
     * @throws ServletException, IOException
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Handle GET request for products
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        // Logic to fetch products and write to response
        // Example: out.write(productService.getAllProducts().toString());
    }

    /**
     * Method to handle POST request for adding a product
     * @param request {@linkplain HttpServletRequest}, response {@linkplain HttpServletResponse}
     * @throws ServletException, IOException
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Handle POST request for adding a product
        StringBuilder sb = ECUtil.readRequestBody(request);
        JSONObject productData = ECUtil.getInstance().convertStringToJSONObject(sb.toString());

        PrintWriter out = response.getWriter();
        response.setContentType("application/json");
        if (productData != null) {
            // Logic to add product
            // Example: productService.addProduct(productData);
            out.write("{\"message\": \"Product added successfully.\"}");
            response.setStatus(HttpServletResponse.SC_OK);
        } else {
            logger.warning("No product data found in the request body.");
            out.write("{\"message\": \"No product data found in the request body.\"}");
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
    }

    /**
     * Method to handle PUT request for updating a product
     * @param request {@linkplain HttpServletRequest}, response {@linkplain HttpServletResponse}
     * @throws ServletException, IOException
     */
    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Handle PUT request for updating a product
        StringBuilder sb = ECUtil.readRequestBody(request);
        JSONObject productData = ECUtil.getInstance().convertStringToJSONObject(sb.toString());

        PrintWriter out = response.getWriter();
        response.setContentType("application/json");
        if (productData != null) {
            // Logic to update product
            // Example: productService.updateProduct(productData);
            out.write("{\"message\": \"Product updated successfully.\"}");
            response.setStatus(HttpServletResponse.SC_OK);
        } else {
            logger.warning("No product data found in the request body.");
            out.write("{\"message\": \"No product data found in the request body.\"}");
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
    }

    /**
     * Method to handle DELETE request for deleting a product
     * @param request {@linkplain HttpServletRequest}, response {@linkplain HttpServletResponse}
     * @throws ServletException, IOException
     */
    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Handle DELETE request for deleting a product
        String pathInfo = request.getPathInfo(); // e.g., "/123"
        int productId = -1;
        if (pathInfo != null && pathInfo.length() > 1) {
            productId = Integer.parseInt(pathInfo.substring(1));
        }

        PrintWriter out = response.getWriter();
        response.setContentType("application/json");
        if (productId != -1) {
            // Logic to delete product
            // Example: productService.deleteProduct(productId);
            out.write("{\"message\": \"Product deleted successfully.\"}");
            response.setStatus(HttpServletResponse.SC_OK);
        } else {
            logger.warning("No product ID found in the request.");
            out.write("{\"message\": \"No product ID found in the request.\"}");
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
    }
}
