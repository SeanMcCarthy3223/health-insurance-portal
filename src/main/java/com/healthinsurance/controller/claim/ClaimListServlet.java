package com.healthinsurance.controller.claim;

import com.healthinsurance.model.Claim;
import com.healthinsurance.model.Policy;
import com.healthinsurance.model.User;
import com.healthinsurance.service.ClaimService;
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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Servlet to handle listing of user claims.
 * Configured via @WebServlet annotation to map to /claim/list
 */
@WebServlet(name = "ClaimListServlet", urlPatterns = {"/claim/list"})
public class ClaimListServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    private static final Logger logger = LogManager.getLogger(ClaimListServlet.class);
    private ClaimService claimService;
    private PolicyService policyService;

    @Override
    public void init() throws ServletException {
        super.init();
        this.claimService = ServiceLocator.getClaimService();
        this.policyService = ServiceLocator.getPolicyService();
        if (this.claimService == null || this.policyService == null) {
            logger.fatal("ClaimService or PolicyService not initialized. ServiceLocator might be misconfigured.");
            throw new ServletException("ClaimService or PolicyService not initialized.");
        }
        logger.info("ClaimListServlet initialized successfully");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        logger.debug("ClaimListServlet: doGet method called");
        
        HttpSession session = request.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("user") : null;
        
        if (user == null) {
            // User not logged in, redirect to login page
            logger.warn("User not logged in. Redirecting to login page.");
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        try {
            // Fetch claims for the logged-in user
            List<Claim> claims = claimService.findByUserId(user.getId());
            
            // Ensure claims is never null - initialize empty list if null
            if (claims == null) {
                logger.debug("ClaimService returned null for user ID: {}. Initializing empty list.", user.getId());
                claims = new ArrayList<>();
            }
            
            // Set claims attribute (empty list is fine)
            request.setAttribute("claims", claims);
            logger.debug("Fetched {} claims for user ID: {}", claims.size(), user.getId());

            // Fetch user's policies to map policy ID to policy number for display
            List<Policy> userPolicies = policyService.findByUserId(user.getId());
            Map<Integer, String> policyNumberMap = new HashMap<>();
            
            if (userPolicies != null && !userPolicies.isEmpty()) {
                policyNumberMap = userPolicies.stream()
                        .collect(Collectors.toMap(
                            Policy::getId, 
                            Policy::getPolicyNumber, 
                            (existing, replacement) -> existing
                        ));
            }
            request.setAttribute("policyNumberMap", policyNumberMap);
            
            // Set active page for header navigation
            request.setAttribute("activePage", "claims");

            // Forward to the JSP page to display claims
            request.getRequestDispatcher("/WEB-INF/views/claim/list.jsp").forward(request, response);
            
        } catch (Exception e) {
            logger.error("Error fetching claims for user ID: " + user.getId(), e);
            
            // Set empty lists to prevent JSP errors and show user-friendly message
            request.setAttribute("claims", new ArrayList<>());
            request.setAttribute("policyNumberMap", new HashMap<>());
            request.setAttribute("error", "Unable to load your claims at this time. Please try again later.");
            request.setAttribute("activePage", "claims");
            
            // Forward to the JSP page instead of error page to show empty state
            request.getRequestDispatcher("/WEB-INF/views/claim/list.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
