/**
 * @author praveenkumar raja
 * @version 1.0
 * @since 2025-05-22
 * */
package com.ecommerce.filters;

import com.as.ecommerce.logging.LoggerHandler;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.logging.Logger;

public class MainFilter implements Filter {

    private static final Logger logger = LoggerHandler.getECommerceLogger();

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Initialization code here

    }

    /**
     * Method user to doFilter
     * @param req
     * @param res
     * @param chain
     * */
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain) {
       try{
           HttpServletRequest request = (HttpServletRequest) req;
           HttpServletResponse response = (HttpServletResponse) res;

           // Allow React app origin
           response.setHeader("Access-Control-Allow-Origin", "*");
           response.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
           response.setHeader("Access-Control-Allow-Headers", "Content-Type, Authorization");
           response.setHeader("Access-Control-Allow-Credentials", "true");

           // Handle preflight requests
           if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
               response.setStatus(HttpServletResponse.SC_OK);
               return;
           }
           logger.info("Processing request for: " + request.getRequestURI());
           chain.doFilter(req, res);
       }catch (IOException | ServletException e) {
           logger.severe("Exception in MainFilter: " + e.getMessage());
       }
    }

    @Override
    public void destroy() {
        // Cleanup code here
    }

}
