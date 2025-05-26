package com.ecommerce.filters;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;

@WebFilter(urlPatterns = {"/*"})
public class MainFilter implements Filter {
    /**
     * @author praveenkumar raja
     * @version 1.0
     * @since 2025-05-22
     * */
    private static final long serialVersionUID = 1L;

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Initialization code here
    }

    /**
     * Method user to doFilter
     * @param request
     * @param response
     * @param chain
     * */
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) {
        // Implement filter logic here
    }

    @Override
    public void destroy() {
        // Cleanup code here
    }

}
