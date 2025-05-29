package com.healthinsurance.filter;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.UUID;

/**
 * Logging filter for request/response logging.
 * This filter logs information about incoming requests and outgoing responses.
 */
public class LoggingFilter implements Filter {
    
    private static final Logger logger = LogManager.getLogger(LoggingFilter.class);
    
    /**
     * Initialize the filter.
     */
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        logger.debug("Initializing LoggingFilter");
    }
    
    /**
     * Filter the request.
     * Logs information about the request and response.
     */
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        
        // Generate a unique request ID
        String requestId = UUID.randomUUID().toString();
        request.setAttribute("requestId", requestId);
        
        // Log request information
        String requestURI = httpRequest.getRequestURI();
        String method = httpRequest.getMethod();
        String remoteAddr = httpRequest.getRemoteAddr();
        String userAgent = httpRequest.getHeader("User-Agent");
        
        logger.info("Request [{}]: {} {} from {} ({})", 
                requestId, method, requestURI, remoteAddr, userAgent);
        
        // Record start time
        long startTime = System.currentTimeMillis();
        
        try {
            // Continue with the request
            chain.doFilter(request, response);
        } finally {
            // Calculate request processing time
            long endTime = System.currentTimeMillis();
            long processingTime = endTime - startTime;
            
            // Log response information
            logger.info("Response [{}]: Completed in {} ms", requestId, processingTime);
        }
    }
    
    /**
     * Clean up resources.
     */
    @Override
    public void destroy() {
        logger.debug("Destroying LoggingFilter");
    }
}
