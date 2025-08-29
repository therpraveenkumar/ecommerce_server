package com.ecommerce.servlets.otp;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

public class ValidateOtpServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession();
        String generatedOtp = (String) session.getAttribute("generatedOtp");
        String enteredOtp = request.getParameter("otp");

        response.setContentType("application/json");

        if (generatedOtp != null && generatedOtp.equals(enteredOtp)) {
            session.setAttribute("otpVerified", true);
            response.getWriter().write("{\"message\":\"OTP verified\"}");
        } else {
            response.setStatus(400);
            response.getWriter().write("{\"error\":\"Invalid OTP\"}");
        }
    }
}
