package com.healthinsurance.util;

import com.healthinsurance.dao.ClaimDAO;
import com.healthinsurance.dao.PolicyDAO;
import com.healthinsurance.dao.UserDAO;
import com.healthinsurance.dao.impl.ClaimDAOImpl;
import com.healthinsurance.dao.impl.PolicyDAOImpl;
import com.healthinsurance.dao.impl.UserDAOImpl;
import com.healthinsurance.service.ClaimService;
import com.healthinsurance.service.PolicyService;
import com.healthinsurance.service.UserService;
import com.healthinsurance.service.impl.ClaimServiceImpl;
import com.healthinsurance.service.impl.PolicyServiceImpl;
import com.healthinsurance.service.impl.UserServiceImpl;

/**
 * Service locator for dependency injection.
 * This class provides a simple service locator pattern implementation
 * to manage dependencies between components.
 */
public class ServiceLocator {
    
    private static UserDAO userDAO;
    private static PolicyDAO policyDAO;
    private static ClaimDAO claimDAO;
    
    private static UserService userService;
    private static PolicyService policyService;
    private static ClaimService claimService;
    
    /**
     * Get the UserDAO instance.
     * 
     * @return the UserDAO instance
     */
    public static synchronized UserDAO getUserDAO() {
        if (userDAO == null) {
            userDAO = new UserDAOImpl();
        }
        return userDAO;
    }
    
    /**
     * Get the PolicyDAO instance.
     * 
     * @return the PolicyDAO instance
     */
    public static synchronized PolicyDAO getPolicyDAO() {
        if (policyDAO == null) {
            policyDAO = new PolicyDAOImpl();
        }
        return policyDAO;
    }
    
    /**
     * Get the ClaimDAO instance.
     * 
     * @return the ClaimDAO instance
     */
    public static synchronized ClaimDAO getClaimDAO() {
        if (claimDAO == null) {
            claimDAO = new ClaimDAOImpl();
        }
        return claimDAO;
    }
    
    /**
     * Get the UserService instance.
     * 
     * @return the UserService instance
     */
    public static synchronized UserService getUserService() {
        if (userService == null) {
            userService = new UserServiceImpl(getUserDAO());
        }
        return userService;
    }
    
    /**
     * Get the PolicyService instance.
     * 
     * @return the PolicyService instance
     */
    public static synchronized PolicyService getPolicyService() {
        if (policyService == null) {
            policyService = new PolicyServiceImpl(getPolicyDAO());
        }
        return policyService;
    }
    
    /**
     * Get the ClaimService instance.
     * 
     * @return the ClaimService instance
     */
    public static synchronized ClaimService getClaimService() {
        if (claimService == null) {
            claimService = new ClaimServiceImpl(getClaimDAO(), getPolicyDAO());
        }
        return claimService;
    }
    
    /**
     * Reset all services and DAOs.
     * Useful for testing or reinitialization.
     */
    public static synchronized void reset() {
        userDAO = null;
        policyDAO = null;
        claimDAO = null;
        userService = null;
        policyService = null;
        claimService = null;
    }
}
