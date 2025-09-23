/**
 * @author praveenkumar raja
 * @version 1.0
 * @since 2025-05-22
 * */
package com.ecommerce.servlets;

import com.as.ecommerce.logging.LoggerHandler;
import com.ecommerce.service.ClientServiceImpl;
import com.ecommerce.tables.CLIENT;
import com.ecommerce.util.ECUtil;
import org.json.JSONArray;
import org.json.JSONObject;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Writer;
import java.util.logging.Logger;

@MultipartConfig
public class ClientServlet extends HttpServlet {
    private static final Logger logger = LoggerHandler.getECommerceLogger();

    /**
     * Method user to handle GET request
     * @param request {@linkplain HttpServletRequest}, response {@linkplain HttpServletResponse}
     * @throws ServletException, IOException
     * */
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Handle GET request
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();

        String pathInfo = request.getPathInfo();

        if(pathInfo != null && pathInfo.length()>1 ) {
            try{
                int clientId = Integer.parseInt(pathInfo.substring(1));
                if(clientId>0){
                    JSONArray clientData = ClientServiceImpl.getInstance().getClientById(clientId);

                    out.println(clientData.toString());
                    response.setStatus(HttpServletResponse.SC_OK);
                } else {
                    logger.warning("Invalid client ID: " + clientId);
                    response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                    out.println("{\"message\": \"Invalid client ID.\"}");
                }
            }catch (NumberFormatException e) {
                logger.warning("Invalid client ID format in the request path: " + pathInfo + " exception: " + e);
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                out.println("{\"message\": \"Invalid client ID format.\"}");
            }

            return;
        }

        JSONArray jsonResponse = ClientServiceImpl.getInstance().getAllClients();
        out.println(jsonResponse.toString());
    }

    /**
     * Method user to handle POST request
     * @param request {@linkplain HttpServletRequest}, response {@linkplain HttpServletResponse}
     * @throws ServletException, IOException
     * */
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        JSONObject requestData = new JSONObject();
        requestData.put(CLIENT.NAME,request.getParameter(CLIENT.NAME));
        requestData.put(CLIENT.PASSWORD,request.getParameter(CLIENT.PASSWORD));
        requestData.put(CLIENT.EMAIL,request.getParameter(CLIENT.EMAIL));
        requestData.put(CLIENT.PHONE_NUMBER,request.getParameter(CLIENT.PHONE_NUMBER));
        requestData.put(CLIENT.ADDRESS,request.getParameter(CLIENT.ADDRESS));
        requestData.put(CLIENT.CITY,request.getParameter(CLIENT.CITY));
        requestData.put(CLIENT.STATE,request.getParameter(CLIENT.STATE));
        requestData.put(CLIENT.COUNTRY,request.getParameter(CLIENT.COUNTRY));
        requestData.put(CLIENT.ZIP,request.getParameter(CLIENT.ZIP));
        requestData.put(CLIENT.CLIENT_TYPE,request.getParameter(CLIENT.CLIENT_TYPE));
        Part profilePicture = request.getPart(CLIENT.PROFILE_PIC_PATH);

        JSONObject responseJson = ClientServiceImpl.getInstance().addClientWorkflow(requestData,profilePicture);
        Writer out = response.getWriter();
        out.write(responseJson.toString());
        response.setContentType("application/json");
        if (responseJson.has("status") && responseJson.get("status").equals("failure")) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        } else {
            response.setStatus(HttpServletResponse.SC_CREATED);
        }
    }

    /**
     * Method user to handle PUT request
     * @param request {@linkplain HttpServletRequest}, response {@linkplain HttpServletResponse}
     * @throws ServletException, IOException
     * */
    @Override
    public void doPut(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Handle PUT request
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        StringBuilder sb = ECUtil.readRequestBody(request);
        JSONObject clientData = ECUtil.getInstance().convertStringToJSONObject(sb.toString());
        String pathInfo = request.getPathInfo(); // e.g., "/89"

        int clientId = -1;
        if (pathInfo != null && pathInfo.length() > 1) {
            clientId = Integer.parseInt(pathInfo.substring(1));
        }

        if (clientData != null && clientId != -1) {
            clientData.put("id", clientId); // Ensure the client ID is set in the JSON object
            ClientServiceImpl.getInstance().updateClient(clientData);
            out.println("{\"message\": \"Client data updated successfully.\"}");
            response.setStatus(HttpServletResponse.SC_OK);
        } else {
            logger.warning("No client data found in the request body.");
            out.println("{\"message\": \"No client data found in the request body.\"}");
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
    }

    /**
     * Method user to handle DELETE request
     * @param request {@linkplain HttpServletRequest}, response {@linkplain HttpServletResponse}
     * @throws ServletException, IOException
     * */
    @Override
    public void doDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Handle DELETE request
        String pathInfo = request.getPathInfo(); // e.g., "/89"
        int clientId = -1;
        try{
            if (pathInfo != null && pathInfo.length() > 1) {
                clientId = Integer.parseInt(pathInfo.substring(1));
            }
        } catch (NumberFormatException e) {
            logger.warning("Invalid client ID format in the request path: " + pathInfo+ " exception: " + e);
        }

        response.setContentType("application/json");
        if (clientId == -1) {
            logger.warning("Client ID not provided in the request path.");
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().println("{\"message\": \"Client ID not provided in the request path.\"}");
            return;
        }

        ClientServiceImpl.getInstance().deleteClient(clientId);

        response.setStatus(HttpServletResponse.SC_OK);
        PrintWriter out = response.getWriter();
        out.println("{\"message\": \"Client with ID " + clientId + " deleted successfully.\"}");
    }


}
