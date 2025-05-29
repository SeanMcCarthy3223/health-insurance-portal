package com.healthinsurance.listener;

import com.healthinsurance.util.DatabaseSchemaUtil;
import com.healthinsurance.util.DatabaseUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

/**
 * Application listener for initialization and cleanup.
 * This listener initializes application resources when the application starts
 * and cleans up resources when the application shuts down.
 */
public class ApplicationListener implements ServletContextListener {
    
    private static final Logger logger = LogManager.getLogger(ApplicationListener.class);
    
    /**
     * Initialize application resources when the application starts.
     */
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        logger.info("Initializing application");
        
        ServletContext context = sce.getServletContext();
        
        try {
            // Initialize database connection pool
            DatabaseUtil.initialize(context);
            logger.info("Database connection pool initialized");
            
            // Initialize database schema
            DatabaseSchemaUtil.initializeSchema();
            logger.info("Database schema initialized");
            
        } catch (Exception e) {
            logger.error("Error initializing application", e);
        }
    }
    
    /**
     * Clean up resources when the application shuts down.
     */
    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        logger.info("Shutting down application");
        
        try {
            // Close database connection pool
            DatabaseUtil.closeConnectionPool();
            logger.info("Database connection pool closed");
            
        } catch (Exception e) {
            logger.error("Error shutting down application", e);
        }
    }
}
