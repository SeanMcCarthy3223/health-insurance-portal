package com.healthinsurance.controller.auth;

import com.healthinsurance.model.User;
import com.healthinsurance.service.UserService;
import com.healthinsurance.util.ServiceLocator;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Servlet controller for user logout.
 * This servlet handles user logout requests.
 */
public class LogoutServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    private static final Logger logger = LogManager.getLogger(LogoutServlet.class);
    
    /**
     * Handle GET requests.
     * Processes the logout request.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        logger.debug("LogoutServlet: doGet");
        
        // Get the session
        HttpSession session = request.getSession(false);
        
        if (session != null) {
            // Log the logout
            if (session.getAttribute("user") != null) {
                User user = (User) session.getAttribute("user");
                logger.info("User logged out: {}", user.getUsername());
            }
            
            // Invalidate the session
            session.invalidate();
        }
        
        // Redirect to login page
        response.sendRedirect(request.getContextPath() + "/login");
    }
    
    /**
     * Handle POST requests.
     * Redirects to GET method.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Redirect to GET method
        doGet(request, response);
    }
}
