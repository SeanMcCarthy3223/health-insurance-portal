package com.healthinsurance.service;

import com.healthinsurance.model.Claim;
import java.util.List;

/**
 * Service interface for Claim-related operations.
 * This interface defines the business operations related to Claim entities.
 */
public interface ClaimService {
    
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
     * Submit a new claim to the system.
     *
     * @param claim the claim to submit
     * @return the submitted claim with ID populated
     */
    Claim submitClaim(Claim claim);
    
    /**
     * Update an existing claim in the system.
     *
     * @param claim the claim to update
     * @return true if successful, false otherwise
     */
    boolean update(Claim claim);
    
    /**
     * Process a claim (approve or deny).
     *
     * @param claimId the ID of the claim to process
     * @param approved whether the claim is approved
     * @param approvedAmount the approved amount (if approved)
     * @param denialReason the reason for denial (if denied)
     * @return the processed claim if successful, null otherwise
     */
    Claim processClaim(int claimId, boolean approved, double approvedAmount, String denialReason);
    
    /**
     * Delete a claim from the system.
     *
     * @param id the ID of the claim to delete
     * @return true if successful, false otherwise
     */
    boolean delete(int id);
    
    /**
     * Generate a unique claim number.
     *
     * @return a unique claim number
     */
    String generateClaimNumber();
}
