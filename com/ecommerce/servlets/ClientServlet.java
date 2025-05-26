package com.ecommerce.servlets;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "ClientServlet", urlPatterns = {"/client"})
public class ClientServlet extends HttpServlet {

    /**
     * Method user to handle GET request
     * @param request {@linkplain HttpServletRequest}, response {@linkplain HttpServletResponse}
     * @throws ServletException, IOException
     * */
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Handle GET request
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<h1>Client Servlet</h1>");
        out.println("<p>This is a response from the ClientServlet.</p>");
    }

    /**
     * Method user to handle POST request
     * @param request {@linkplain HttpServletRequest}, response {@linkplain HttpServletResponse}
     * @throws ServletException, IOException
     * */
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Handle POST request
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<h1>Client Servlet</h1>");
        out.println("<p>This is a response from the ClientServlet.</p>");
    }

    /**
     * Method user to handle PUT request
     * @param request {@linkplain HttpServletRequest}, response {@linkplain HttpServletResponse}
     * @throws ServletException, IOException
     * */
    @Override
    public void doPut(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Handle PUT request
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<h1>Client Servlet</h1>");
        out.println("<p>This is a response from the ClientServlet.</p>");
    }

    /**
     * Method user to handle DELETE request
     * @param request {@linkplain HttpServletRequest}, response {@linkplain HttpServletResponse}
     * @throws ServletException, IOException
     * */
    @Override
    public void doDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Handle DELETE request
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<h1>Client Servlet</h1>");
        out.println("<p>This is a response from the ClientServlet.</p>");
    }
}
