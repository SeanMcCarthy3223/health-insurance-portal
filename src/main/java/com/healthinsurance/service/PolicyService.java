package com.healthinsurance.service;

import com.healthinsurance.model.Policy;
import java.util.List;

/**
 * Service interface for Policy-related operations.
 * This interface defines the business operations related to Policy entities.
 */
public interface PolicyService {
    
    /**
     * Find a policy by its ID.
     *
     * @param id the policy ID
     * @return the policy if found, null otherwise
     */
    Policy findById(int id);
    
    /**
     * Find a policy by its policy number.
     *
     * @param policyNumber the policy number
     * @return the policy if found, null otherwise
     */
    Policy findByPolicyNumber(String policyNumber);
    
    /**
     * Get all policies in the system.
     *
     * @return a list of all policies
     */
    List<Policy> findAll();
    
    /**
     * Find all policies for a specific user.
     *
     * @param userId the user ID
     * @return a list of policies for the user
     */
    List<Policy> findByUserId(int userId);
    
    /**
     * Find policies by their status.
     *
     * @param status the status to search for
     * @return a list of policies with the specified status
     */
    List<Policy> findByStatus(String status);
    
    /**
     * Find policies by their type.
     *
     * @param policyType the policy type to search for
     * @return a list of policies with the specified type
     */
    List<Policy> findByType(String policyType);
    
    /**
     * Create a new policy in the system.
     *
     * @param policy the policy to create
     * @return the created policy with ID populated
     */
    Policy create(Policy policy);
    
    /**
     * Update an existing policy in the system.
     *
     * @param policy the policy to update
     * @return true if successful, false otherwise
     */
    boolean update(Policy policy);
    
    /**
     * Delete a policy from the system.
     *
     * @param id the ID of the policy to delete
     * @return true if successful, false otherwise
     */
    boolean delete(int id);
    
    /**
     * Generate a unique policy number.
     *
     * @return a unique policy number
     */
    String generatePolicyNumber();
    
    /**
     * Renew a policy with updated dates and possibly updated premium.
     *
     * @param policyId the ID of the policy to renew
     * @param newPremium the new premium amount (optional, use -1 to keep current premium)
     * @return the renewed policy if successful, null otherwise
     */
    Policy renewPolicy(int policyId, double newPremium);
    
    /**
     * Cancel a policy.
     *
     * @param policyId the ID of the policy to cancel
     * @return true if successful, false otherwise
     */
    boolean cancelPolicy(int policyId);
}
