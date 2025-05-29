package com.healthinsurance.util;

import java.sql.Connection;
import java.sql.SQLException;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.servlet.ServletContext;
import javax.sql.DataSource;
import org.apache.commons.dbcp2.BasicDataSource;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Utility class for database operations.
 * This class provides methods for obtaining database connections and managing the connection pool.
 */
public class DatabaseUtil {
    
    private static final Logger logger = LogManager.getLogger(DatabaseUtil.class);
    private static BasicDataSource dataSource;
    
    /**
     * Private constructor to prevent instantiation.
     */
    private DatabaseUtil() {
        // Private constructor to prevent instantiation
    }
    
    /**
     * Initializes the database connection pool.
     * 
     * @param context the servlet context containing database configuration
     */
    public static void initialize(ServletContext context) {
        if (dataSource == null) {
            synchronized (DatabaseUtil.class) {
                if (dataSource == null) {
                    try {
                        String dbUrl = context.getInitParameter("dbUrl");
                        String dbUser = context.getInitParameter("dbUser");
                        String dbPassword = context.getInitParameter("dbPassword");
                        
                        logger.info("Initializing database connection pool with URL: {}", dbUrl);
                        
                        BasicDataSource ds = new BasicDataSource();
                        ds.setUrl(dbUrl);
                        ds.setUsername(dbUser);
                        ds.setPassword(dbPassword);
                        ds.setMinIdle(5);
                        ds.setMaxIdle(10);
                        ds.setMaxOpenPreparedStatements(100);
                        ds.setDriverClassName("org.h2.Driver");
                        
                        dataSource = ds;
                        
                        logger.info("Database connection pool initialized successfully");
                    } catch (Exception e) {
                        logger.error("Failed to initialize database connection pool", e);
                        throw new RuntimeException("Failed to initialize database connection pool", e);
                    }
                }
            }
        }
    }
    
    /**
     * Gets a connection from the connection pool.
     * 
     * @return a database connection
     * @throws SQLException if a database access error occurs
     */
    public static Connection getConnection() throws SQLException {
        if (dataSource == null) {
            throw new SQLException("Database connection pool has not been initialized");
        }
        return dataSource.getConnection();
    }
    
    /**
     * Closes the database connection pool.
     */
    public static void closeConnectionPool() {
        if (dataSource != null) {
            try {
                dataSource.close();
                logger.info("Database connection pool closed successfully");
            } catch (SQLException e) {
                logger.error("Error closing database connection pool", e);
            }
        }
    }
}
