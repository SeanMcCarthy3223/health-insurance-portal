package com.healthinsurance.controller.user;

import com.healthinsurance.model.Claim;
import com.healthinsurance.model.Policy;
import com.healthinsurance.model.User;
import com.healthinsurance.service.ClaimService;
import com.healthinsurance.service.PolicyService;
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
 * Servlet controller for user profile.
 * This servlet handles user profile requests.
 */
public class UserProfileServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    private static final Logger logger = LogManager.getLogger(UserProfileServlet.class);
    private UserService userService;
    private PolicyService policyService;
    private ClaimService claimService;
    
    /**
     * Initialize the servlet.
     */
    @Override
    public void init() throws ServletException {
        super.init();
        userService = ServiceLocator.getUserService();
        policyService = ServiceLocator.getPolicyService();
        claimService = ServiceLocator.getClaimService();
    }
    
    /**
     * Handle GET requests.
     * Displays the user profile page.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        logger.debug("UserProfileServlet: doGet");
        
        // Get user from session
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            // Redirect to login page
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        User user = (User) session.getAttribute("user");
        
        // Get active policies count
        List<Policy> activePolicies = policyService.findByUserId(user.getId());
        int activePoliciesCount = 0;
        for (Policy policy : activePolicies) {
            if ("ACTIVE".equals(policy.getStatus())) {
                activePoliciesCount++;
            }
        }
        
        // Get pending claims count
        List<Claim> userClaims = claimService.findByUserId(user.getId());
        int pendingClaimsCount = 0;
        for (Claim claim : userClaims) {
            if ("SUBMITTED".equals(claim.getStatus()) || "UNDER_REVIEW".equals(claim.getStatus())) {
                pendingClaimsCount++;
            }
        }
        
        // Set attributes for the view
        request.setAttribute("user", user);
        request.setAttribute("activePoliciesCount", activePoliciesCount);
        request.setAttribute("pendingClaimsCount", pendingClaimsCount);
        
        // Forward to profile page
        request.getRequestDispatcher("/WEB-INF/views/user/profile.jsp").forward(request, response);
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
