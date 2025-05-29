package com.healthinsurance.service.impl;

import com.healthinsurance.dao.ClaimDAO;
import com.healthinsurance.dao.PolicyDAO;
import com.healthinsurance.model.Claim;
import com.healthinsurance.model.Policy;
import com.healthinsurance.service.ClaimService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Random;

/**
 * Implementation of the ClaimService interface.
 * This class provides the business logic for Claim-related operations.
 */
public class ClaimServiceImpl implements ClaimService {
    
    private static final Logger logger = LogManager.getLogger(ClaimServiceImpl.class);
    private final ClaimDAO claimDAO;
    private final PolicyDAO policyDAO;
    private final Random random = new Random();
    
    /**
     * Constructor with dependency injection.
     * 
     * @param claimDAO the ClaimDAO implementation
     * @param policyDAO the PolicyDAO implementation
     */
    public ClaimServiceImpl(ClaimDAO claimDAO, PolicyDAO policyDAO) {
        this.claimDAO = claimDAO;
        this.policyDAO = policyDAO;
    }
    
    /**
     * Find a claim by its ID.
     *
     * @param id the claim ID
     * @return the claim if found, null otherwise
     */
    @Override
    public Claim findById(int id) {
        logger.debug("Finding claim by ID: {}", id);
        return claimDAO.findById(id);
    }
    
    /**
     * Find a claim by its claim number.
     *
     * @param claimNumber the claim number
     * @return the claim if found, null otherwise
     */
    @Override
    public Claim findByClaimNumber(String claimNumber) {
        logger.debug("Finding claim by claim number: {}", claimNumber);
        return claimDAO.findByClaimNumber(claimNumber);
    }
    
    /**
     * Get all claims in the system.
     *
     * @return a list of all claims
     */
    @Override
    public List<Claim> findAll() {
        logger.debug("Finding all claims");
        return claimDAO.findAll();
    }
    
    /**
     * Find all claims for a specific user.
     *
     * @param userId the user ID
     * @return a list of claims for the user
     */
    @Override
    public List<Claim> findByUserId(int userId) {
        logger.debug("Finding claims by user ID: {}", userId);
        return claimDAO.findByUserId(userId);
    }
    
    /**
     * Find all claims for a specific policy.
     *
     * @param policyId the policy ID
     * @return a list of claims for the policy
     */
    @Override
    public List<Claim> findByPolicyId(int policyId) {
        logger.debug("Finding claims by policy ID: {}", policyId);
        return claimDAO.findByPolicyId(policyId);
    }
    
    /**
     * Find claims by their status.
     *
     * @param status the status to search for
     * @return a list of claims with the specified status
     */
    @Override
    public List<Claim> findByStatus(String status) {
        logger.debug("Finding claims by status: {}", status);
        return claimDAO.findByStatus(status);
    }
    
    /**
     * Submit a new claim to the system.
     *
     * @param claim the claim to submit
     * @return the submitted claim with ID populated
     */
    @Override
    public Claim submitClaim(Claim claim) {
        logger.debug("Submitting new claim for policy: {}", claim.getPolicyId());
        
        // Validate policy exists and is active
        Policy policy = policyDAO.findById(claim.getPolicyId());
        if (policy == null) {
            logger.warn("Policy not found for claim submission: {}", claim.getPolicyId());
            return null;
        }
        
        if (!"ACTIVE".equals(policy.getStatus())) {
            logger.warn("Policy not active for claim submission: {}", claim.getPolicyId());
            return null;
        }
        
        // Generate claim number if not provided
        if (claim.getClaimNumber() == null || claim.getClaimNumber().isEmpty()) {
            claim.setClaimNumber(generateClaimNumber());
        }
        
        // Set default status if not provided
        if (claim.getStatus() == null || claim.getStatus().isEmpty()) {
            claim.setStatus("SUBMITTED");
        }
        
        // Set submission date if not provided
        if (claim.getSubmissionDate() == null) {
            claim.setSubmissionDate(new Date());
        }
        
        // Set timestamps
        Date now = new Date();
        claim.setCreatedAt(now);
        claim.setUpdatedAt(now);
        
        // Save the claim
        return claimDAO.save(claim);
    }
    
    /**
     * Update an existing claim in the system.
     *
     * @param claim the claim to update
     * @return true if successful, false otherwise
     */
    @Override
    public boolean update(Claim claim) {
        logger.debug("Updating claim: {}", claim.getId());
        
        // Check if claim exists
        Claim existingClaim = claimDAO.findById(claim.getId());
        if (existingClaim == null) {
            logger.warn("Claim not found for update: {}", claim.getId());
            return false;
        }
        
        // Update timestamp
        claim.setUpdatedAt(new Date());
        
        // Update the claim
        return claimDAO.update(claim);
    }
    
    /**
     * Process a claim (approve or deny).
     *
     * @param claimId the ID of the claim to process
     * @param approved whether the claim is approved
     * @param approvedAmount the approved amount (if approved)
     * @param denialReason the reason for denial (if denied)
     * @return the processed claim if successful, null otherwise
     */
    @Override
    public Claim processClaim(int claimId, boolean approved, double approvedAmount, String denialReason) {
        logger.debug("Processing claim: {}", claimId);
        
        // Find the claim
        Claim claim = claimDAO.findById(claimId);
        if (claim == null) {
            logger.warn("Claim not found for processing: {}", claimId);
            return null;
        }
        
        // Check if claim is eligible for processing
        if (!"SUBMITTED".equals(claim.getStatus()) && !"UNDER_REVIEW".equals(claim.getStatus())) {
            logger.warn("Claim not eligible for processing, status: {}", claim.getStatus());
            return null;
        }
        
        // Update claim status and details
        if (approved) {
            claim.setStatus("APPROVED");
            claim.setApprovedAmount(approvedAmount);
            claim.setDenialReason(null);
        } else {
            claim.setStatus("DENIED");
            claim.setApprovedAmount(0);
            claim.setDenialReason(denialReason);
        }
        
        // Set processed date
        claim.setProcessedDate(new Date());
        
        // Update timestamp
        claim.setUpdatedAt(new Date());
        
        // Update the claim
        if (claimDAO.update(claim)) {
            return claim;
        } else {
            return null;
        }
    }
    
    /**
     * Delete a claim from the system.
     *
     * @param id the ID of the claim to delete
     * @return true if successful, false otherwise
     */
    @Override
    public boolean delete(int id) {
        logger.debug("Deleting claim: {}", id);
        return claimDAO.delete(id);
    }
    
    /**
     * Generate a unique claim number.
     *
     * @return a unique claim number
     */
    @Override
    public String generateClaimNumber() {
        // Format: CLM-YYYYMMDD-XXXXX where XXXXX is a random 5-digit number
        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH) + 1; // Month is 0-based
        int day = cal.get(Calendar.DAY_OF_MONTH);
        
        String dateStr = String.format("%04d%02d%02d", year, month, day);
        String randomStr = String.format("%05d", random.nextInt(100000));
        
        String claimNumber = "CLM-" + dateStr + "-" + randomStr;
        
        // Check if claim number already exists
        if (claimDAO.findByClaimNumber(claimNumber) != null) {
            // Recursively try again with a different random number
            return generateClaimNumber();
        }
        
        return claimNumber;
    }
}
