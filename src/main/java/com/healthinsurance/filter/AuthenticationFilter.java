package com.healthinsurance.filter;

import com.healthinsurance.model.User;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Authentication filter for protecting restricted resources.
 * This filter checks if the user is authenticated before allowing access to protected resources.
 */
public class AuthenticationFilter implements Filter {
    
    private static final Logger logger = LogManager.getLogger(AuthenticationFilter.class);
    
    /**
     * Initialize the filter.
     */
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        logger.debug("Initializing AuthenticationFilter");
    }
    
    /**
     * Filter the request.
     * Checks if the user is authenticated and has appropriate role for the requested resource.
     */
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        
        String requestURI = httpRequest.getRequestURI();
        logger.debug("AuthenticationFilter: Filtering request to {}", requestURI);
        
        // Get the session
        HttpSession session = httpRequest.getSession(false);
        
        // Check if user is authenticated
        boolean isAuthenticated = (session != null && session.getAttribute("user") != null);
        
        if (!isAuthenticated) {
            logger.warn("Unauthenticated access attempt to {}", requestURI);
            
            // Store the requested URL for redirect after login
            httpRequest.getSession().setAttribute("requestedURL", requestURI);
            
            // Redirect to login page
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/login");
            return;
        }
        
        // Check role-based access for admin resources
        if (requestURI.contains("/admin/")) {
            User user = (User) session.getAttribute("user");
            
            if (!"ADMIN".equals(user.getRole())) {
                logger.warn("Unauthorized access attempt to admin resource by user: {}", user.getUsername());
                
                // Redirect to access denied page
                httpResponse.sendRedirect(httpRequest.getContextPath() + "/accessDenied");
                return;
            }
        }
        
        // User is authenticated and authorized, continue with the request
        chain.doFilter(request, response);
    }
    
    /**
     * Clean up resources.
     */
    @Override
    public void destroy() {
        logger.debug("Destroying AuthenticationFilter");
    }
}
