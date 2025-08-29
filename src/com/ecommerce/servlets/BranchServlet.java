/**
 * @author praveenkumar raja
 * @version 1.0
 * @since 2025-05-22
 */
package com.ecommerce.servlets;

import com.ecommerce.service.BranchService;
import com.ecommerce.util.ECUtil;
import org.json.JSONArray;
import org.json.JSONObject;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class BranchServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // Handle GET requests for branch information
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        response.setStatus(HttpServletResponse.SC_OK);

        JSONArray branchInfo;
        String URI = request.getPathInfo();
        String ClientId = request.getParameter("clientId");
        if (URI == null || URI.isEmpty() || URI.equals("/")) {
            branchInfo = BranchService.getInstance().getAllBranches();
        } else if (ClientId != null && !ClientId.isEmpty()) {
            int clientId = Integer.parseInt(ClientId);
            branchInfo = BranchService.getInstance().getBranchByClientId(clientId);
        } else {
            int branchId = Integer.parseInt(URI.substring(1));
            branchInfo = BranchService.getInstance().getBranchById(branchId);
        }
        out.write(branchInfo.toString());
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        StringBuilder sb = ECUtil.readRequestBody(request);

        JSONObject clientData = ECUtil.getInstance().convertStringToJSONObject(sb.toString());
        JSONObject responseData = BranchService.getInstance().addBranch(clientData);
        if (responseData.get("status").equals("success")) {
            response.setStatus(HttpServletResponse.SC_CREATED);
        } else {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
        out.write(responseData.toString());
    }

    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        StringBuilder sb = ECUtil.readRequestBody(request);
        String URI = request.getPathInfo();
        if (URI == null || URI.isEmpty() || URI.equals("/")) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.write("{\"message\": \"Branch ID is required for update.\"}");
            return;
        }
        int branchId = Integer.parseInt(URI.substring(1));
        JSONObject branchData = ECUtil.getInstance().convertStringToJSONObject(sb.toString());
        branchData.put("branchId", branchId); // Ensure branchId is included in the data
        JSONObject responseData = BranchService.getInstance().updateBranch(branchData);
        if (responseData.get("status").equals("success")) {
            response.setStatus(HttpServletResponse.SC_OK);
        } else {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
        out.write(responseData.toString());
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        String URI = request.getPathInfo();
        if (URI == null || URI.isEmpty() || URI.equals("/")) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.write("{\"message\": \"Branch ID is required for deletion.\"}");
            return;
        }
        int branchId = Integer.parseInt(URI.substring(1));
        BranchService.getInstance().deleteBranchById(branchId);
    }

    @Override
    public String getServletInfo() {
        return "Branch Servlet for handling branch-related operations";
    }

}
