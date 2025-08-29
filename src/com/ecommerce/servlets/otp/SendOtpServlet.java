package com.ecommerce.servlets.otp;

import com.as.ecommerce.logging.LoggerHandler;
import com.ecommerce.util.EmailUtil;
import com.ecommerce.util.OtpUtil;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.Writer;
import java.util.logging.Logger;

public class SendOtpServlet extends HttpServlet {
    private static final Logger LOGGER = LoggerHandler.getECommerceLogger();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Writer out = response.getWriter();
        response.setContentType("application/json");
        try{
            String email = request.getParameter("email");
            String otp = OtpUtil.generateOTP(6); // Assuming you have an OtpGenerator class to generate OTPs
            EmailUtil.sendOtpEmail(email,otp);

            HttpSession session = request.getSession();
            session.setAttribute("generatedOtp", otp);
            session.setAttribute("otpVerified", false);

            response.setStatus(HttpServletResponse.SC_OK);
            out.write("{\"status\":\"success\", \"message\":\"OTP sent successfully.\"}");
        }catch (Exception e) {
            LOGGER.severe("Error while sending OTP email: " + e.getMessage());
        }
        response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        out.write("{\"status\":\"failure\", \"message\":\"Failed to send OTP. Please check the email address.\"}");
    }
}
