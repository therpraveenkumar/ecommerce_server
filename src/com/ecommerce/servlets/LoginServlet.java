/**
 * @author praveenkumar raja
 * @version 1.0
 * @since 2025-05-22
 * */
package com.ecommerce.servlets;

import com.as.ecommerce.logging.LoggerHandler;
import com.ecommerce.service.ClientServiceImpl;
import com.ecommerce.util.ECUtil;
import org.json.JSONObject;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.logging.Logger;

public class LoginServlet extends HttpServlet {
    private static final Logger logger = LoggerHandler.getECommerceLogger();

    /**
     * Method user to handle POST request for login
     * @param request {@linkplain HttpServletRequest}, response {@linkplain HttpServletResponse}
     * @throws IOException
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        StringBuilder sb = ECUtil.readRequestBody(request);
        JSONObject clientData = ECUtil.getInstance().convertStringToJSONObject(sb.toString());

        PrintWriter out = response.getWriter();
        response.setContentType("application/json");
        JSONObject data = ClientServiceImpl.getInstance().loginWorkFlow(clientData);
        if(data.get("status").equals("success"))
            response.setStatus(HttpServletResponse.SC_OK);
        else
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
        logger.info("login status : " + data.get("status"));
        out.write(data.toString());
    }
}
