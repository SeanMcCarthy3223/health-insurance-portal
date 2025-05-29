package com.healthinsurance.listener;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.servlet.http.HttpSession;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

/**
 * Session listener for tracking session lifecycle.
 * This listener tracks session creation and destruction events.
 */
public class SessionListener implements HttpSessionListener {
    
    private static final Logger logger = LogManager.getLogger(SessionListener.class);
    
    /**
     * Handle session creation event.
     */
    @Override
    public void sessionCreated(HttpSessionEvent se) {
        HttpSession session = se.getSession();
        logger.debug("Session created: {}", session.getId());
        
        // Set session timeout (in seconds)
        session.setMaxInactiveInterval(1800); // 30 minutes
    }
    
    /**
     * Handle session destruction event.
     */
    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
        HttpSession session = se.getSession();
        logger.debug("Session destroyed: {}", session.getId());
    }
}
