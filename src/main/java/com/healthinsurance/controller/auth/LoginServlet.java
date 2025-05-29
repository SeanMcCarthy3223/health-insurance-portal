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
 * Servlet controller for user login.
 * This servlet handles user authentication requests.
 */
public class LoginServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    private static final Logger logger = LogManager.getLogger(LoginServlet.class);
    private UserService userService;
    
    /**
     * Initialize the servlet.
     */
    @Override
    public void init() throws ServletException {
        super.init();
        userService = ServiceLocator.getUserService();
    }
    
    /**
     * Handle GET requests.
     * Displays the login form.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        logger.debug("LoginServlet: doGet");
        
        // Check if user is already logged in
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("user") != null) {
            // Redirect to home page
            response.sendRedirect(request.getContextPath() + "/home");
            return;
        }
        
        // Forward to login page
        request.getRequestDispatcher("/WEB-INF/views/auth/login.jsp").forward(request, response);
    }
    
    /**
     * Handle POST requests.
     * Processes the login form submission.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        logger.debug("LoginServlet: doPost");
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        // Validate input
        if (username == null || username.trim().isEmpty() || 
            password == null || password.trim().isEmpty()) {
            
            request.setAttribute("error", "Username and password are required");
            request.getRequestDispatcher("/WEB-INF/views/auth/login.jsp").forward(request, response);
            return;
        }
        
        // Authenticate user
        User user = userService.authenticate(username, password);
        
        if (user != null) {
            // Authentication successful
            logger.info("User authenticated successfully: {}", username);
            
            // Create session
            HttpSession session = request.getSession(true);
            session.setAttribute("user", user);
            session.setAttribute("userId", user.getId());
            session.setAttribute("userRole", user.getRole());
            
            // Redirect based on user role
            if ("ADMIN".equals(user.getRole())) {
                response.sendRedirect(request.getContextPath() + "/admin/dashboard");
            } else {
                response.sendRedirect(request.getContextPath() + "/user/profile");
            }
        } else {
            // Authentication failed
            logger.warn("Authentication failed for user: {}", username);
            
            request.setAttribute("error", "Invalid username or password");
            request.getRequestDispatcher("/WEB-INF/views/auth/login.jsp").forward(request, response);
        }
    }
}
