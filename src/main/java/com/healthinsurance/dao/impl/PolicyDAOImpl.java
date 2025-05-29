package com.healthinsurance.dao.impl;

import com.healthinsurance.dao.PolicyDAO;
import com.healthinsurance.model.Policy;
import com.healthinsurance.util.DatabaseUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Implementation of the PolicyDAO interface.
 * This class provides concrete implementations for database operations related to Policy entities.
 */
public class PolicyDAOImpl implements PolicyDAO {
    
    private static final Logger logger = LogManager.getLogger(PolicyDAOImpl.class);
    
    /**
     * Find a policy by its ID.
     *
     * @param id the policy ID
     * @return the policy if found, null otherwise
     */
    @Override
    public Policy findById(int id) {
        String sql = "SELECT * FROM policies WHERE id = ?";
        Policy policy = null;
        
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    policy = mapResultSetToPolicy(rs);
                }
            }
        } catch (SQLException e) {
            logger.error("Error finding policy by ID: " + id, e);
        }
        
        return policy;
    }
    
    /**
     * Find a policy by its policy number.
     *
     * @param policyNumber the policy number
     * @return the policy if found, null otherwise
     */
    @Override
    public Policy findByPolicyNumber(String policyNumber) {
        String sql = "SELECT * FROM policies WHERE policy_number = ?";
        Policy policy = null;
        
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, policyNumber);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    policy = mapResultSetToPolicy(rs);
                }
            }
        } catch (SQLException e) {
            logger.error("Error finding policy by policy number: " + policyNumber, e);
        }
        
        return policy;
    }
    
    /**
     * Get all policies in the system.
     *
     * @return a list of all policies
     */
    @Override
    public List<Policy> findAll() {
        String sql = "SELECT * FROM policies";
        List<Policy> policies = new ArrayList<>();
        
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                policies.add(mapResultSetToPolicy(rs));
            }
        } catch (SQLException e) {
            logger.error("Error finding all policies", e);
        }
        
        return policies;
    }
    
    /**
     * Find all policies for a specific user.
     *
     * @param userId the user ID
     * @return a list of policies for the user
     */
    @Override
    public List<Policy> findByUserId(int userId) {
        String sql = "SELECT * FROM policies WHERE user_id = ?";
        List<Policy> policies = new ArrayList<>();
        
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    policies.add(mapResultSetToPolicy(rs));
                }
            }
        } catch (SQLException e) {
            logger.error("Error finding policies by user ID: " + userId, e);
        }
        
        return policies;
    }
    
    /**
     * Find policies by their status.
     *
     * @param status the status to search for
     * @return a list of policies with the specified status
     */
    @Override
    public List<Policy> findByStatus(String status) {
        String sql = "SELECT * FROM policies WHERE status = ?";
        List<Policy> policies = new ArrayList<>();
        
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, status);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    policies.add(mapResultSetToPolicy(rs));
                }
            }
        } catch (SQLException e) {
            logger.error("Error finding policies by status: " + status, e);
        }
        
        return policies;
    }
    
    /**
     * Find policies by their type.
     *
     * @param policyType the policy type to search for
     * @return a list of policies with the specified type
     */
    @Override
    public List<Policy> findByType(String policyType) {
        String sql = "SELECT * FROM policies WHERE policy_type = ?";
        List<Policy> policies = new ArrayList<>();
        
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, policyType);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    policies.add(mapResultSetToPolicy(rs));
                }
            }
        } catch (SQLException e) {
            logger.error("Error finding policies by type: " + policyType, e);
        }
        
        return policies;
    }
    
    /**
     * Save a new policy to the database.
     *
     * @param policy the policy to save
     * @return the saved policy with ID populated
     */
    @Override
    public Policy save(Policy policy) {
        String sql = "INSERT INTO policies (policy_number, user_id, policy_type, coverage_level, " +
                     "premium_amount, deductible_amount, coverage_limit, start_date, end_date, " +
                     "status, created_at, updated_at) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            Timestamp now = new Timestamp(System.currentTimeMillis());
            
            stmt.setString(1, policy.getPolicyNumber());
            stmt.setInt(2, policy.getUserId());
            stmt.setString(3, policy.getPolicyType());
            stmt.setString(4, policy.getCoverageLevel());
            stmt.setDouble(5, policy.getPremiumAmount());
            stmt.setDouble(6, policy.getDeductibleAmount());
            stmt.setDouble(7, policy.getCoverageLimit());
            stmt.setDate(8, policy.getStartDate() != null ? new java.sql.Date(policy.getStartDate().getTime()) : null);
            stmt.setDate(9, policy.getEndDate() != null ? new java.sql.Date(policy.getEndDate().getTime()) : null);
            stmt.setString(10, policy.getStatus());
            stmt.setTimestamp(11, now);
            stmt.setTimestamp(12, now);
            
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows == 0) {
                throw new SQLException("Creating policy failed, no rows affected.");
            }
            
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    policy.setId(generatedKeys.getInt(1));
                    policy.setCreatedAt(new Date(now.getTime()));
                    policy.setUpdatedAt(new Date(now.getTime()));
                } else {
                    throw new SQLException("Creating policy failed, no ID obtained.");
                }
            }
        } catch (SQLException e) {
            logger.error("Error saving policy: " + policy.getPolicyNumber(), e);
            return null;
        }
        
        return policy;
    }
    
    /**
     * Update an existing policy in the database.
     *
     * @param policy the policy to update
     * @return true if successful, false otherwise
     */
    @Override
    public boolean update(Policy policy) {
        String sql = "UPDATE policies SET policy_number = ?, user_id = ?, policy_type = ?, " +
                     "coverage_level = ?, premium_amount = ?, deductible_amount = ?, " +
                     "coverage_limit = ?, start_date = ?, end_date = ?, status = ?, " +
                     "updated_at = ? WHERE id = ?";
        
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            Timestamp now = new Timestamp(System.currentTimeMillis());
            
            stmt.setString(1, policy.getPolicyNumber());
            stmt.setInt(2, policy.getUserId());
            stmt.setString(3, policy.getPolicyType());
            stmt.setString(4, policy.getCoverageLevel());
            stmt.setDouble(5, policy.getPremiumAmount());
            stmt.setDouble(6, policy.getDeductibleAmount());
            stmt.setDouble(7, policy.getCoverageLimit());
            stmt.setDate(8, policy.getStartDate() != null ? new java.sql.Date(policy.getStartDate().getTime()) : null);
            stmt.setDate(9, policy.getEndDate() != null ? new java.sql.Date(policy.getEndDate().getTime()) : null);
            stmt.setString(10, policy.getStatus());
            stmt.setTimestamp(11, now);
            stmt.setInt(12, policy.getId());
            
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows > 0) {
                policy.setUpdatedAt(new Date(now.getTime()));
                return true;
            }
            
        } catch (SQLException e) {
            logger.error("Error updating policy: " + policy.getId(), e);
        }
        
        return false;
    }
    
    /**
     * Delete a policy from the database.
     *
     * @param id the ID of the policy to delete
     * @return true if successful, false otherwise
     */
    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM policies WHERE id = ?";
        
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            
            int affectedRows = stmt.executeUpdate();
            
            return affectedRows > 0;
            
        } catch (SQLException e) {
            logger.error("Error deleting policy: " + id, e);
        }
        
        return false;
    }
    
    /**
     * Maps a ResultSet to a Policy object.
     *
     * @param rs the ResultSet containing policy data
     * @return a populated Policy object
     * @throws SQLException if a database access error occurs
     */
    private Policy mapResultSetToPolicy(ResultSet rs) throws SQLException {
        Policy policy = new Policy();
        policy.setId(rs.getInt("id"));
        policy.setPolicyNumber(rs.getString("policy_number"));
        policy.setUserId(rs.getInt("user_id"));
        policy.setPolicyType(rs.getString("policy_type"));
        policy.setCoverageLevel(rs.getString("coverage_level"));
        policy.setPremiumAmount(rs.getDouble("premium_amount"));
        policy.setDeductibleAmount(rs.getDouble("deductible_amount"));
        policy.setCoverageLimit(rs.getDouble("coverage_limit"));
        policy.setStartDate(rs.getDate("start_date"));
        policy.setEndDate(rs.getDate("end_date"));
        policy.setStatus(rs.getString("status"));
        policy.setCreatedAt(rs.getTimestamp("created_at"));
        policy.setUpdatedAt(rs.getTimestamp("updated_at"));
        return policy;
    }
}
