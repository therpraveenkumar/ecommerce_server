package com.ecommerce.servlets;

import com.ecommerce.service.ClientServiceImpl;
import com.ecommerce.util.ECUtil;
import org.json.JSONObject;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.logging.Logger;

@WebServlet(name = "ClientServlet", urlPatterns = {"/client"})
public class ClientServlet extends HttpServlet {
    private static final Logger logger = Logger.getLogger("ECommerce");

    /**
     * Method user to handle GET request
     * @param request {@linkplain HttpServletRequest}, response {@linkplain HttpServletResponse}
     * @throws ServletException, IOException
     * */
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Handle GET request
        response.setContentType("json");
        PrintWriter out = response.getWriter();
        JSONObject jsonResponse = ClientServiceImpl.getInstance().getAllClients();
        out.println(jsonResponse.toString());
    }

    /**
     * Method user to handle POST request
     * @param request {@linkplain HttpServletRequest}, response {@linkplain HttpServletResponse}
     * @throws ServletException, IOException
     * */
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Handle POST request
        StringBuilder sb = ECUtil.readRequestBody(request);
        JSONObject clientData = ECUtil.getInstance().convertStringToJSONObject(sb.toString());

        PrintWriter out = response.getWriter();
        response.setContentType("application/json");
        if (clientData != null) {
            ClientServiceImpl.getInstance().addClient(clientData);
            response.setStatus(HttpServletResponse.SC_CREATED);
            out.write("{\"message\": \"Account created successfully.\"}");
            response.setStatus(HttpServletResponse.SC_OK);
        }
        else{
            logger.warning("No client data found in the request body.");
            out.write("{\"message\": \"No client data found in the request body.\"}");
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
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
