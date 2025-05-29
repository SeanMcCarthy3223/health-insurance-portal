package com.healthinsurance.model;

import java.util.Date;

/**
 * Represents an insurance policy in the system.
 * This class encapsulates all details related to a health insurance policy.
 */
public class Policy {
    private int id;
    private String policyNumber;
    private int userId; // Foreign key to User
    private String policyType; // e.g., "MEDICARE", "MEDICAID", "PRIVATE"
    private String coverageLevel; // e.g., "BASIC", "STANDARD", "PREMIUM"
    private double premiumAmount;
    private double deductibleAmount;
    private double coverageLimit;
    private Date startDate;
    private Date endDate;
    private String status; // e.g., "ACTIVE", "EXPIRED", "CANCELLED"
    private Date createdAt;
    private Date updatedAt;

    // Constructors
    public Policy() {}

    public Policy(int id, String policyNumber, int userId, String policyType, String coverageLevel,
                 double premiumAmount, double deductibleAmount, double coverageLimit,
                 Date startDate, Date endDate, String status, Date createdAt, Date updatedAt) {
        this.id = id;
        this.policyNumber = policyNumber;
        this.userId = userId;
        this.policyType = policyType;
        this.coverageLevel = coverageLevel;
        this.premiumAmount = premiumAmount;
        this.deductibleAmount = deductibleAmount;
        this.coverageLimit = coverageLimit;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPolicyNumber() {
        return policyNumber;
    }

    public void setPolicyNumber(String policyNumber) {
        this.policyNumber = policyNumber;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getPolicyType() {
        return policyType;
    }

    public void setPolicyType(String policyType) {
        this.policyType = policyType;
    }

    public String getCoverageLevel() {
        return coverageLevel;
    }

    public void setCoverageLevel(String coverageLevel) {
        this.coverageLevel = coverageLevel;
    }

    public double getPremiumAmount() {
        return premiumAmount;
    }

    public void setPremiumAmount(double premiumAmount) {
        this.premiumAmount = premiumAmount;
    }

    public double getDeductibleAmount() {
        return deductibleAmount;
    }

    public void setDeductibleAmount(double deductibleAmount) {
        this.deductibleAmount = deductibleAmount;
    }

    public double getCoverageLimit() {
        return coverageLimit;
    }

    public void setCoverageLimit(double coverageLimit) {
        this.coverageLimit = coverageLimit;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public String toString() {
        return "Policy{" +
               "id=" + id +
               ", policyNumber='" + policyNumber + '\'' +
               ", userId=" + userId +
               ", policyType='" + policyType + '\'' +
               ", coverageLevel='" + coverageLevel + '\'' +
               ", premiumAmount=" + premiumAmount +
               ", deductibleAmount=" + deductibleAmount +
               ", coverageLimit=" + coverageLimit +
               ", startDate=" + startDate +
               ", endDate=" + endDate +
               ", status='" + status + '\'' +
               ", createdAt=" + createdAt +
               ", updatedAt=" + updatedAt +
               '}';
    }
}
