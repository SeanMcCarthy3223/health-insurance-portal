package com.healthinsurance.dao.impl;

import com.healthinsurance.dao.ClaimDAO;
import com.healthinsurance.model.Claim;
import com.healthinsurance.util.DatabaseUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Implementation of the ClaimDAO interface.
 * This class provides concrete implementations for database operations related to Claim entities.
 */
public class ClaimDAOImpl implements ClaimDAO {
    
    private static final Logger logger = LogManager.getLogger(ClaimDAOImpl.class);
    
    /**
     * Find a claim by its ID.
     *
     * @param id the claim ID
     * @return the claim if found, null otherwise
     */
    @Override
    public Claim findById(int id) {
        String sql = "SELECT * FROM claims WHERE id = ?";
        Claim claim = null;
        
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    claim = mapResultSetToClaim(rs);
                }
            }
        } catch (SQLException e) {
            logger.error("Error finding claim by ID: " + id, e);
        }
        
        return claim;
    }
    
    /**
     * Find a claim by its claim number.
     *
     * @param claimNumber the claim number
     * @return the claim if found, null otherwise
     */
    @Override
    public Claim findByClaimNumber(String claimNumber) {
        String sql = "SELECT * FROM claims WHERE claim_number = ?";
        Claim claim = null;
        
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, claimNumber);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    claim = mapResultSetToClaim(rs);
                }
            }
        } catch (SQLException e) {
            logger.error("Error finding claim by claim number: " + claimNumber, e);
        }
        
        return claim;
    }
    
    /**
     * Get all claims in the system.
     *
     * @return a list of all claims
     */
    @Override
    public List<Claim> findAll() {
        String sql = "SELECT * FROM claims";
        List<Claim> claims = new ArrayList<>();
        
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                claims.add(mapResultSetToClaim(rs));
            }
        } catch (SQLException e) {
            logger.error("Error finding all claims", e);
        }
        
        return claims;
    }
    
    /**
     * Find all claims for a specific user.
     *
     * @param userId the user ID
     * @return a list of claims for the user
     */
    @Override
    public List<Claim> findByUserId(int userId) {
        String sql = "SELECT * FROM claims WHERE user_id = ?";
        List<Claim> claims = new ArrayList<>();
        
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    claims.add(mapResultSetToClaim(rs));
                }
            }
        } catch (SQLException e) {
            logger.error("Error finding claims by user ID: " + userId, e);
        }
        
        return claims;
    }
    
    /**
     * Find all claims for a specific policy.
     *
     * @param policyId the policy ID
     * @return a list of claims for the policy
     */
    @Override
    public List<Claim> findByPolicyId(int policyId) {
        String sql = "SELECT * FROM claims WHERE policy_id = ?";
        List<Claim> claims = new ArrayList<>();
        
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, policyId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    claims.add(mapResultSetToClaim(rs));
                }
            }
        } catch (SQLException e) {
            logger.error("Error finding claims by policy ID: " + policyId, e);
        }
        
        return claims;
    }
    
    /**
     * Find claims by their status.
     *
     * @param status the status to search for
     * @return a list of claims with the specified status
     */
    @Override
    public List<Claim> findByStatus(String status) {
        String sql = "SELECT * FROM claims WHERE status = ?";
        List<Claim> claims = new ArrayList<>();
        
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, status);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    claims.add(mapResultSetToClaim(rs));
                }
            }
        } catch (SQLException e) {
            logger.error("Error finding claims by status: " + status, e);
        }
        
        return claims;
    }
    
    /**
     * Save a new claim to the database.
     *
     * @param claim the claim to save
     * @return the saved claim with ID populated
     */
    @Override
    public Claim save(Claim claim) {
        String sql = "INSERT INTO claims (claim_number, policy_id, user_id, service_date, " +
                     "provider_name, diagnosis_code, procedure_code, claim_amount, " +
                     "approved_amount, status, denial_reason, submission_date, " +
                     "processed_date, created_at, updated_at) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            Timestamp now = new Timestamp(System.currentTimeMillis());
            
            stmt.setString(1, claim.getClaimNumber());
            stmt.setInt(2, claim.getPolicyId());
            stmt.setInt(3, claim.getUserId());
            stmt.setDate(4, claim.getServiceDate() != null ? new java.sql.Date(claim.getServiceDate().getTime()) : null);
            stmt.setString(5, claim.getProviderName());
            stmt.setString(6, claim.getDiagnosisCode());
            stmt.setString(7, claim.getProcedureCode());
            stmt.setDouble(8, claim.getClaimAmount());
            stmt.setDouble(9, claim.getApprovedAmount());
            stmt.setString(10, claim.getStatus());
            stmt.setString(11, claim.getDenialReason());
            stmt.setDate(12, claim.getSubmissionDate() != null ? new java.sql.Date(claim.getSubmissionDate().getTime()) : null);
            stmt.setDate(13, claim.getProcessedDate() != null ? new java.sql.Date(claim.getProcessedDate().getTime()) : null);
            stmt.setTimestamp(14, now);
            stmt.setTimestamp(15, now);
            
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows == 0) {
                throw new SQLException("Creating claim failed, no rows affected.");
            }
            
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    claim.setId(generatedKeys.getInt(1));
                    claim.setCreatedAt(new Date(now.getTime()));
                    claim.setUpdatedAt(new Date(now.getTime()));
                } else {
                    throw new SQLException("Creating claim failed, no ID obtained.");
                }
            }
        } catch (SQLException e) {
            logger.error("Error saving claim: " + claim.getClaimNumber(), e);
            return null;
        }
        
        return claim;
    }
    
    /**
     * Update an existing claim in the database.
     *
     * @param claim the claim to update
     * @return true if successful, false otherwise
     */
    @Override
    public boolean update(Claim claim) {
        String sql = "UPDATE claims SET claim_number = ?, policy_id = ?, user_id = ?, " +
                     "service_date = ?, provider_name = ?, diagnosis_code = ?, " +
                     "procedure_code = ?, claim_amount = ?, approved_amount = ?, " +
                     "status = ?, denial_reason = ?, submission_date = ?, " +
                     "processed_date = ?, updated_at = ? WHERE id = ?";
        
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            Timestamp now = new Timestamp(System.currentTimeMillis());
            
            stmt.setString(1, claim.getClaimNumber());
            stmt.setInt(2, claim.getPolicyId());
            stmt.setInt(3, claim.getUserId());
            stmt.setDate(4, claim.getServiceDate() != null ? new java.sql.Date(claim.getServiceDate().getTime()) : null);
            stmt.setString(5, claim.getProviderName());
            stmt.setString(6, claim.getDiagnosisCode());
            stmt.setString(7, claim.getProcedureCode());
            stmt.setDouble(8, claim.getClaimAmount());
            stmt.setDouble(9, claim.getApprovedAmount());
            stmt.setString(10, claim.getStatus());
            stmt.setString(11, claim.getDenialReason());
            stmt.setDate(12, claim.getSubmissionDate() != null ? new java.sql.Date(claim.getSubmissionDate().getTime()) : null);
            stmt.setDate(13, claim.getProcessedDate() != null ? new java.sql.Date(claim.getProcessedDate().getTime()) : null);
            stmt.setTimestamp(14, now);
            stmt.setInt(15, claim.getId());
            
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows > 0) {
                claim.setUpdatedAt(new Date(now.getTime()));
                return true;
            }
            
        } catch (SQLException e) {
            logger.error("Error updating claim: " + claim.getId(), e);
        }
        
        return false;
    }
    
    /**
     * Delete a claim from the database.
     *
     * @param id the ID of the claim to delete
     * @return true if successful, false otherwise
     */
    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM claims WHERE id = ?";
        
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            
            int affectedRows = stmt.executeUpdate();
            
            return affectedRows > 0;
            
        } catch (SQLException e) {
            logger.error("Error deleting claim: " + id, e);
        }
        
        return false;
    }
    
    /**
     * Maps a ResultSet to a Claim object.
     *
     * @param rs the ResultSet containing claim data
     * @return a populated Claim object
     * @throws SQLException if a database access error occurs
     */
    private Claim mapResultSetToClaim(ResultSet rs) throws SQLException {
        Claim claim = new Claim();
        claim.setId(rs.getInt("id"));
        claim.setClaimNumber(rs.getString("claim_number"));
        claim.setPolicyId(rs.getInt("policy_id"));
        claim.setUserId(rs.getInt("user_id"));
        claim.setServiceDate(rs.getDate("service_date"));
        claim.setProviderName(rs.getString("provider_name"));
        claim.setDiagnosisCode(rs.getString("diagnosis_code"));
        claim.setProcedureCode(rs.getString("procedure_code"));
        claim.setClaimAmount(rs.getDouble("claim_amount"));
        claim.setApprovedAmount(rs.getDouble("approved_amount"));
        claim.setStatus(rs.getString("status"));
        claim.setDenialReason(rs.getString("denial_reason"));
        claim.setSubmissionDate(rs.getDate("submission_date"));
        claim.setProcessedDate(rs.getDate("processed_date"));
        claim.setCreatedAt(rs.getTimestamp("created_at"));
        claim.setUpdatedAt(rs.getTimestamp("updated_at"));
        return claim;
    }
}
