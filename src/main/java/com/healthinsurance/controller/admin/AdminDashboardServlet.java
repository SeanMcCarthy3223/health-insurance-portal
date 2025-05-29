package com.healthinsurance.controller.admin;

import com.healthinsurance.model.User;
import com.healthinsurance.service.UserService;
import com.healthinsurance.util.ServiceLocator;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Servlet controller for admin dashboard.
 * This servlet handles admin dashboard requests.
 */
public class AdminDashboardServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    private static final Logger logger = LogManager.getLogger(AdminDashboardServlet.class);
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
     * Displays the admin dashboard page.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        logger.debug("AdminDashboardServlet: doGet");
        
        // Get user from session
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            // Redirect to login page
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        User user = (User) session.getAttribute("user");
        
        // Check if user is admin
        if (!"ADMIN".equals(user.getRole())) {
            logger.warn("Non-admin user attempted to access admin dashboard: {}", user.getUsername());
            response.sendRedirect(request.getContextPath() + "/accessDenied");
            return;
        }
        
        // Get user statistics
        int totalUsers = userService.findAll().size();
        int adminUsers = userService.findByRole("ADMIN").size();
        int customerUsers = userService.findByRole("CUSTOMER").size();
        int agentUsers = userService.findByRole("AGENT").size();
        
        // Set attributes for the view
        request.setAttribute("totalUsers", totalUsers);
        request.setAttribute("adminUsers", adminUsers);
        request.setAttribute("customerUsers", customerUsers);
        request.setAttribute("agentUsers", agentUsers);
        
        // Forward to admin dashboard page
        request.getRequestDispatcher("/WEB-INF/views/admin/dashboard.jsp").forward(request, response);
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
