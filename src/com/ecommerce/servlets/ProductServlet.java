package com.ecommerce.servlets;

import com.as.ecommerce.logging.LoggerHandler;
import com.ecommerce.service.ProductService;
import com.ecommerce.service.asset.AssetHandler;
import com.ecommerce.util.ECUtil;
import org.json.JSONArray;
import org.json.JSONObject;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

@MultipartConfig
public class ProductServlet extends HttpServlet {
    private static final Logger logger = LoggerHandler.getECommerceLogger();

    /**
     * Method to handle GET request for products
     *
     * @param request {@linkplain HttpServletRequest}, response {@linkplain HttpServletResponse}
     * @throws IOException
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // Handle GET request for products
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        String pathInfo = request.getPathInfo(); // e.g., "/123" or "/search?query=abc"
        String searchQuery = request.getParameter("search");
        String branchId = request.getParameter("branchId");
        int productId = -1;
        try{
            if (pathInfo != null && pathInfo.length() > 1) {
                productId = Integer.parseInt(pathInfo.substring(1));
            }
        } catch (NumberFormatException e) {
            logger.warning("Invalid product ID format in the request: " + pathInfo);
        }

        JSONArray jsonResponse;
        if( productId != -1) {
            logger.info("Fetching product with ID: " + productId);
            jsonResponse = ProductService.getInstance().getProductById(productId);
        }
        else if (searchQuery != null && !searchQuery.isEmpty()) {
            logger.info("Searching for products with query: " + searchQuery);
            jsonResponse = ProductService.getInstance().filterProducts(searchQuery);
        } else if (branchId != null && !branchId.isEmpty()) {
            logger.info("Fetching products for branch ID: " + branchId);
            jsonResponse = ProductService.getInstance().getProductsByBranchId(Integer.parseInt(branchId));
        } else {
            logger.info("Fetching all products.");
            jsonResponse = ProductService.getInstance().getAllProducts();
        }

        if (jsonResponse != null) {
            response.setStatus(HttpServletResponse.SC_OK);
            out.write(jsonResponse.toString());
        } else {
            logger.warning("No products found.");
            out.write("{\"message\": \"No products found.\"}");
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
        }

        // Logic to fetch products and write to response
        // Example: out.write(productService.getAllProducts().toString());
    }

    /**
     * Method to handle POST request for adding a product
     *
     * @param request {@linkplain HttpServletRequest}, response {@linkplain HttpServletResponse}
     * @throws IOException
     */
//    @Override
//    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
//        // Handle POST request for adding a product
//        StringBuilder sb = ECUtil.readRequestBody(request);
//        JSONArray productData = ECUtil.getInstance().readJSONArray(sb.toString());
//
//        PrintWriter out = response.getWriter();
//        response.setContentType("application/json");
//        boolean isAdded = ProductService.getInstance().addProduct(productData);
//        if (isAdded) {
//            out.write("{\"message\": \"Product added successfully.\"}");
//            response.setStatus(HttpServletResponse.SC_OK);
//        } else {
//            logger.warning("Failed to add product. Invalid data or database error.");
//            out.write("{\"message\": \"Failed to add product. Invalid data or database error.\"}");
//            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
//        }
//    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {


        JSONObject productJson = new JSONObject();
        List<Part> imageParts = new ArrayList<>();

        for (Part part : request.getParts()) {
            String name = part.getName();
            if (part.getContentType() == null) {
                productJson.put(name, request.getParameter(name));
            } else {
                imageParts.add(part);
            }
        }
        logger.info("Received product data: " + productJson.toString());
        JSONObject productResponse = ProductService.getInstance().addProductWorkflow(productJson, imageParts);
        response.setContentType("application/json");
        if (productResponse.getString("status").equals("success")) {
            response.setStatus(HttpServletResponse.SC_OK);
        } else {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }

        response.getWriter().write(productResponse.toString());
    }

    private String getFileExtension(Part part) {
        String contentDisp = part.getHeader("content-disposition");
        for (String cd : contentDisp.split(";")) {
            if (cd.trim().startsWith("filename")) {
                String fileName = cd.substring(cd.indexOf('=') + 1).trim().replace("\"", "");
                return fileName.contains(".") ? fileName.substring(fileName.lastIndexOf(".")) : "";
            }
        }
        return "";
    }

    /**
     * Method to handle PUT request for updating a product
     *
     * @param request {@linkplain HttpServletRequest}, response {@linkplain HttpServletResponse}
     * @throws IOException
     */
    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response) throws  IOException {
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
     *
     * @param request {@linkplain HttpServletRequest}, response {@linkplain HttpServletResponse}
     * @throws ServletException, IOException
     */
    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws  IOException {
        // Handle DELETE request for deleting a product
        String pathInfo = request.getPathInfo(); // e.g., "/123"
        int productId = -1;
        try {
            if (pathInfo != null && pathInfo.length() > 1) {
                productId = Integer.parseInt(pathInfo.substring(1));
            }
        } catch (NumberFormatException e) {
            logger.warning("Invalid product ID format in the request: " + pathInfo);
        }

        PrintWriter out = response.getWriter();
        response.setContentType("application/json");
        if (productId != -1) {
            JSONObject jsonObject = ProductService.getInstance().deleteProduct(productId);
            out.write(jsonObject.toString());
            if( jsonObject.getString("status").equals("success")) {
                logger.info("Product with ID " + productId + " deleted successfully.");
                response.setStatus(HttpServletResponse.SC_OK);
                return;
            } else {
                logger.warning("Failed to delete product with ID " + productId + ": " + jsonObject.getString("message"));
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
        }
        logger.warning("No product ID found in the request.");
        out.write("{\"status\": \"failure\",\"message\": \"No product ID found in the request.\"}");
        response.setStatus(HttpServletResponse.SC_BAD_REQUEST);

    }
}
