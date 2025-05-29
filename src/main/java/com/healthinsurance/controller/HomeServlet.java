package com.healthinsurance.controller;

import com.healthinsurance.model.User;
import com.healthinsurance.service.UserService;
import com.healthinsurance.util.ServiceLocator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Servlet controller for the home page.
 * This servlet handles requests to the application's home page.
 */
public class HomeServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    private static final Logger logger = LogManager.getLogger(HomeServlet.class);
    private UserService userService;
    
    /**
     * Initialize the servlet.
     */
    @Override
    public void init() throws ServletException {
        super.init();
        try {
            this.userService = ServiceLocator.getUserService();
            if (this.userService == null) {
                logger.error("UserService not initialized in HomeServlet.");
                throw new ServletException("UserService not initialized.");
    }
            logger.debug("HomeServlet initialized with UserService.");
        } catch (Exception e) {
            logger.error("Error initializing HomeServlet: ", e);
            throw new ServletException("Error initializing HomeServlet", e);
        }
    }
    
    /**
     * Handle GET requests.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        logger.info("HomeServlet: doGet method invoked. Request URI: {}", request.getRequestURI());
        // Get user from session if logged in
        HttpSession session = request.getSession(false);
        User user = null;
        if (session != null) {
            user = (User) session.getAttribute("user");
        }

        if (user != null) {
            logger.debug("User found in session: {}", user.getUsername());
            if ("ADMIN".equals(user.getRole())) {
                logger.info("Admin user detected, redirecting to admin dashboard.");
                response.sendRedirect(request.getContextPath() + "/admin/dashboard");
                return;
            }
        } else {
            logger.debug("No user found in session or session is null.");
    }
    
        logger.info("Forwarding request to /WEB-INF/views/home.jsp");
        try {
            request.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(request, response);
            logger.debug("Successfully forwarded to home.jsp");
        } catch (Exception e) {
            logger.error("Error forwarding to home.jsp: ", e);
            // Optionally, rethrow or handle more gracefully
            throw e; 
        }
    }
    
    /**
     * Handle POST requests.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        logger.info("HomeServlet: doPost method invoked. Redirecting to doGet.");
        doGet(request, response);
    }
}
