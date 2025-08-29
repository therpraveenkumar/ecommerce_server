package com.ecommerce.servlets;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

public class OrderServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession();
        Boolean otpVerified = (Boolean) session.getAttribute("otpVerified");

        if (otpVerified != null && otpVerified) {
            // proceed with order logic (insert into Order table etc.)
            response.setStatus(HttpServletResponse.SC_OK);
            response.getWriter().write("Order placed successfully!");
        } else {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.getWriter().write("OTP not verified. Cannot place order.");
        }
    }
}
