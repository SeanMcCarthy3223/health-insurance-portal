package com.healthinsurance.controller.policy;

import com.healthinsurance.model.Policy;
import com.healthinsurance.model.User;
import com.healthinsurance.service.PolicyService;
import com.healthinsurance.util.ServiceLocator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Servlet to handle listing of user policies.
 * Configured via @WebServlet annotation to map to /policy/list
 */
@WebServlet(name = "PolicyListServlet", urlPatterns = {"/policy/list"})
public class PolicyListServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    private static final Logger logger = LogManager.getLogger(PolicyListServlet.class);
    private PolicyService policyService;

    @Override
    public void init() throws ServletException {
        super.init();
        this.policyService = ServiceLocator.getPolicyService();
        if (this.policyService == null) {
            logger.fatal("PolicyService not initialized. ServiceLocator might be misconfigured.");
            throw new ServletException("PolicyService not initialized.");
        }
        logger.info("PolicyListServlet initialized successfully");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        logger.debug("PolicyListServlet: doGet method called");
        
        HttpSession session = request.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("user") : null;
        
        if (user == null) {
            // User not logged in, redirect to login page
            logger.warn("User not logged in. Redirecting to login page.");
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        try {
            // Fetch policies for the logged-in user
            List<Policy> policies = policyService.findByUserId(user.getId());
            
            // Ensure policies is never null - initialize empty list if null
            if (policies == null) {
                logger.debug("PolicyService returned null for user ID: {}. Initializing empty list.", user.getId());
                policies = new ArrayList<>();
            }
            
            // Set policies attribute (empty list is fine)
            request.setAttribute("policies", policies);
            logger.debug("Fetched {} policies for user ID: {}", policies.size(), user.getId());

            // Set active page for header navigation
            request.setAttribute("activePage", "policies");

            // Forward to the JSP page to display policies
            request.getRequestDispatcher("/WEB-INF/views/policy/list.jsp").forward(request, response);
            
        } catch (Exception e) {
            logger.error("Error fetching policies for user ID: " + user.getId(), e);
            
            // Set an empty list to prevent JSP errors and show user-friendly message
            request.setAttribute("policies", new ArrayList<>());
            request.setAttribute("error", "Unable to load your policies at this time. Please try again later.");
            request.setAttribute("activePage", "policies");
            
            // Forward to the JSP page instead of error page to show empty state
            request.getRequestDispatcher("/WEB-INF/views/policy/list.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
