package com.healthinsurance.dao;

import com.healthinsurance.model.Claim;
import java.util.List;

/**
 * Data Access Object interface for Claim entity.
 * This interface defines the standard operations to be performed on the Claim model.
 */
public interface ClaimDAO {
    
    /**
     * Find a claim by its ID.
     *
     * @param id the claim ID
     * @return the claim if found, null otherwise
     */
    Claim findById(int id);
    
    /**
     * Find a claim by its claim number.
     *
     * @param claimNumber the claim number
     * @return the claim if found, null otherwise
     */
    Claim findByClaimNumber(String claimNumber);
    
    /**
     * Get all claims in the system.
     *
     * @return a list of all claims
     */
    List<Claim> findAll();
    
    /**
     * Find all claims for a specific user.
     *
     * @param userId the user ID
     * @return a list of claims for the user
     */
    List<Claim> findByUserId(int userId);
    
    /**
     * Find all claims for a specific policy.
     *
     * @param policyId the policy ID
     * @return a list of claims for the policy
     */
    List<Claim> findByPolicyId(int policyId);
    
    /**
     * Find claims by their status.
     *
     * @param status the status to search for
     * @return a list of claims with the specified status
     */
    List<Claim> findByStatus(String status);
    
    /**
     * Save a new claim to the database.
     *
     * @param claim the claim to save
     * @return the saved claim with ID populated
     */
    Claim save(Claim claim);
    
    /**
     * Update an existing claim in the database.
     *
     * @param claim the claim to update
     * @return true if successful, false otherwise
     */
    boolean update(Claim claim);
    
    /**
     * Delete a claim from the database.
     *
     * @param id the ID of the claim to delete
     * @return true if successful, false otherwise
     */
    boolean delete(int id);
}
