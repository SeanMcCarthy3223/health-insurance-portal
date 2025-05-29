package com.healthinsurance.dao;

import com.healthinsurance.model.Policy;
import java.util.List;

/**
 * Data Access Object interface for Policy entity.
 * This interface defines the standard operations to be performed on the Policy model.
 */
public interface PolicyDAO {
    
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
     * Save a new policy to the database.
     *
     * @param policy the policy to save
     * @return the saved policy with ID populated
     */
    Policy save(Policy policy);
    
    /**
     * Update an existing policy in the database.
     *
     * @param policy the policy to update
     * @return true if successful, false otherwise
     */
    boolean update(Policy policy);
    
    /**
     * Delete a policy from the database.
     *
     * @param id the ID of the policy to delete
     * @return true if successful, false otherwise
     */
    boolean delete(int id);
}
