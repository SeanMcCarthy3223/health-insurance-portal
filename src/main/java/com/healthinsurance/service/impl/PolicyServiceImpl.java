package com.healthinsurance.service.impl;

import com.healthinsurance.dao.PolicyDAO;
import com.healthinsurance.model.Policy;
import com.healthinsurance.service.PolicyService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Random;

/**
 * Implementation of the PolicyService interface.
 * This class provides the business logic for Policy-related operations.
 */
public class PolicyServiceImpl implements PolicyService {
    
    private static final Logger logger = LogManager.getLogger(PolicyServiceImpl.class);
    private final PolicyDAO policyDAO;
    private final Random random = new Random();
    
    /**
     * Constructor with dependency injection.
     * 
     * @param policyDAO the PolicyDAO implementation
     */
    public PolicyServiceImpl(PolicyDAO policyDAO) {
        this.policyDAO = policyDAO;
    }
    
    /**
     * Find a policy by its ID.
     *
     * @param id the policy ID
     * @return the policy if found, null otherwise
     */
    @Override
    public Policy findById(int id) {
        logger.debug("Finding policy by ID: {}", id);
        return policyDAO.findById(id);
    }
    
    /**
     * Find a policy by its policy number.
     *
     * @param policyNumber the policy number
     * @return the policy if found, null otherwise
     */
    @Override
    public Policy findByPolicyNumber(String policyNumber) {
        logger.debug("Finding policy by policy number: {}", policyNumber);
        return policyDAO.findByPolicyNumber(policyNumber);
    }
    
    /**
     * Get all policies in the system.
     *
     * @return a list of all policies
     */
    @Override
    public List<Policy> findAll() {
        logger.debug("Finding all policies");
        return policyDAO.findAll();
    }
    
    /**
     * Find all policies for a specific user.
     *
     * @param userId the user ID
     * @return a list of policies for the user
     */
    @Override
    public List<Policy> findByUserId(int userId) {
        logger.debug("Finding policies by user ID: {}", userId);
        return policyDAO.findByUserId(userId);
    }
    
    /**
     * Find policies by their status.
     *
     * @param status the status to search for
     * @return a list of policies with the specified status
     */
    @Override
    public List<Policy> findByStatus(String status) {
        logger.debug("Finding policies by status: {}", status);
        return policyDAO.findByStatus(status);
    }
    
    /**
     * Find policies by their type.
     *
     * @param policyType the policy type to search for
     * @return a list of policies with the specified type
     */
    @Override
    public List<Policy> findByType(String policyType) {
        logger.debug("Finding policies by type: {}", policyType);
        return policyDAO.findByType(policyType);
    }
    
    /**
     * Create a new policy in the system.
     *
     * @param policy the policy to create
     * @return the created policy with ID populated
     */
    @Override
    public Policy create(Policy policy) {
        logger.debug("Creating new policy for user: {}", policy.getUserId());
        
        // Generate policy number if not provided
        if (policy.getPolicyNumber() == null || policy.getPolicyNumber().isEmpty()) {
            policy.setPolicyNumber(generatePolicyNumber());
        }
        
        // Set default status if not provided
        if (policy.getStatus() == null || policy.getStatus().isEmpty()) {
            policy.setStatus("ACTIVE");
        }
        
        // Set timestamps
        Date now = new Date();
        policy.setCreatedAt(now);
        policy.setUpdatedAt(now);
        
        // Save the policy
        return policyDAO.save(policy);
    }
    
    /**
     * Update an existing policy in the system.
     *
     * @param policy the policy to update
     * @return true if successful, false otherwise
     */
    @Override
    public boolean update(Policy policy) {
        logger.debug("Updating policy: {}", policy.getId());
        
        // Check if policy exists
        Policy existingPolicy = policyDAO.findById(policy.getId());
        if (existingPolicy == null) {
            logger.warn("Policy not found for update: {}", policy.getId());
            return false;
        }
        
        // Update timestamp
        policy.setUpdatedAt(new Date());
        
        // Update the policy
        return policyDAO.update(policy);
    }
    
    /**
     * Delete a policy from the system.
     *
     * @param id the ID of the policy to delete
     * @return true if successful, false otherwise
     */
    @Override
    public boolean delete(int id) {
        logger.debug("Deleting policy: {}", id);
        return policyDAO.delete(id);
    }
    
    /**
     * Generate a unique policy number.
     *
     * @return a unique policy number
     */
    @Override
    public String generatePolicyNumber() {
        // Format: POL-YYYYMMDD-XXXXX where XXXXX is a random 5-digit number
        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH) + 1; // Month is 0-based
        int day = cal.get(Calendar.DAY_OF_MONTH);
        
        String dateStr = String.format("%04d%02d%02d", year, month, day);
        String randomStr = String.format("%05d", random.nextInt(100000));
        
        String policyNumber = "POL-" + dateStr + "-" + randomStr;
        
        // Check if policy number already exists
        if (policyDAO.findByPolicyNumber(policyNumber) != null) {
            // Recursively try again with a different random number
            return generatePolicyNumber();
        }
        
        return policyNumber;
    }
    
    /**
     * Renew a policy with updated dates and possibly updated premium.
     *
     * @param policyId the ID of the policy to renew
     * @param newPremium the new premium amount (optional, use -1 to keep current premium)
     * @return the renewed policy if successful, null otherwise
     */
    @Override
    public Policy renewPolicy(int policyId, double newPremium) {
        logger.debug("Renewing policy: {}", policyId);
        
        // Find the policy
        Policy policy = policyDAO.findById(policyId);
        if (policy == null) {
            logger.warn("Policy not found for renewal: {}", policyId);
            return null;
        }
        
        // Check if policy is eligible for renewal
        if (!"ACTIVE".equals(policy.getStatus()) && !"EXPIRED".equals(policy.getStatus())) {
            logger.warn("Policy not eligible for renewal, status: {}", policy.getStatus());
            return null;
        }
        
        // Calculate new start and end dates
        Calendar cal = Calendar.getInstance();
        
        // If policy is expired, start from today
        if ("EXPIRED".equals(policy.getStatus())) {
            policy.setStartDate(cal.getTime());
        } else {
            // If policy is active, start from end date
            cal.setTime(policy.getEndDate());
            cal.add(Calendar.DATE, 1);
            policy.setStartDate(cal.getTime());
        }
        
        // Set end date to one year from start date
        cal.setTime(policy.getStartDate());
        cal.add(Calendar.YEAR, 1);
        cal.add(Calendar.DATE, -1);
        policy.setEndDate(cal.getTime());
        
        // Update premium if provided
        if (newPremium >= 0) {
            policy.setPremiumAmount(newPremium);
        }
        
        // Set status to ACTIVE
        policy.setStatus("ACTIVE");
        
        // Update timestamp
        policy.setUpdatedAt(new Date());
        
        // Update the policy
        if (policyDAO.update(policy)) {
            return policy;
        } else {
            return null;
        }
    }
    
    /**
     * Cancel a policy.
     *
     * @param policyId the ID of the policy to cancel
     * @return true if successful, false otherwise
     */
    @Override
    public boolean cancelPolicy(int policyId) {
        logger.debug("Cancelling policy: {}", policyId);
        
        // Find the policy
        Policy policy = policyDAO.findById(policyId);
        if (policy == null) {
            logger.warn("Policy not found for cancellation: {}", policyId);
            return false;
        }
        
        // Check if policy is eligible for cancellation
        if (!"ACTIVE".equals(policy.getStatus())) {
            logger.warn("Policy not eligible for cancellation, status: {}", policy.getStatus());
            return false;
        }
        
        // Set status to CANCELLED
        policy.setStatus("CANCELLED");
        
        // Update timestamp
        policy.setUpdatedAt(new Date());
        
        // Update the policy
        return policyDAO.update(policy);
    }
}
