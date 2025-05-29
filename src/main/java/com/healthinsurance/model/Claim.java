package com.healthinsurance.model;

import java.util.Date;

/**
 * Represents an insurance claim in the system.
 * This class encapsulates all details related to a health insurance claim.
 */
public class Claim {
    private int id;
    private String claimNumber;
    private int policyId; // Foreign key to Policy
    private int userId; // Foreign key to User
    private Date serviceDate;
    private String providerName;
    private String diagnosisCode;
    private String procedureCode;
    private double claimAmount;
    private double approvedAmount;
    private String status; // e.g., "SUBMITTED", "UNDER_REVIEW", "APPROVED", "DENIED"
    private String denialReason;
    private Date submissionDate;
    private Date processedDate;
    private Date createdAt;
    private Date updatedAt;

    // Constructors
    public Claim() {}

    public Claim(int id, String claimNumber, int policyId, int userId, Date serviceDate,
                String providerName, String diagnosisCode, String procedureCode,
                double claimAmount, double approvedAmount, String status,
                String denialReason, Date submissionDate, Date processedDate,
                Date createdAt, Date updatedAt) {
        this.id = id;
        this.claimNumber = claimNumber;
        this.policyId = policyId;
        this.userId = userId;
        this.serviceDate = serviceDate;
        this.providerName = providerName;
        this.diagnosisCode = diagnosisCode;
        this.procedureCode = procedureCode;
        this.claimAmount = claimAmount;
        this.approvedAmount = approvedAmount;
        this.status = status;
        this.denialReason = denialReason;
        this.submissionDate = submissionDate;
        this.processedDate = processedDate;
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

    public String getClaimNumber() {
        return claimNumber;
    }

    public void setClaimNumber(String claimNumber) {
        this.claimNumber = claimNumber;
    }

    public int getPolicyId() {
        return policyId;
    }

    public void setPolicyId(int policyId) {
        this.policyId = policyId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public Date getServiceDate() {
        return serviceDate;
    }

    public void setServiceDate(Date serviceDate) {
        this.serviceDate = serviceDate;
    }

    public String getProviderName() {
        return providerName;
    }

    public void setProviderName(String providerName) {
        this.providerName = providerName;
    }

    public String getDiagnosisCode() {
        return diagnosisCode;
    }

    public void setDiagnosisCode(String diagnosisCode) {
        this.diagnosisCode = diagnosisCode;
    }

    public String getProcedureCode() {
        return procedureCode;
    }

    public void setProcedureCode(String procedureCode) {
        this.procedureCode = procedureCode;
    }

    public double getClaimAmount() {
        return claimAmount;
    }

    public void setClaimAmount(double claimAmount) {
        this.claimAmount = claimAmount;
    }

    public double getApprovedAmount() {
        return approvedAmount;
    }

    public void setApprovedAmount(double approvedAmount) {
        this.approvedAmount = approvedAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDenialReason() {
        return denialReason;
    }

    public void setDenialReason(String denialReason) {
        this.denialReason = denialReason;
    }

    public Date getSubmissionDate() {
        return submissionDate;
    }

    public void setSubmissionDate(Date submissionDate) {
        this.submissionDate = submissionDate;
    }

    public Date getProcessedDate() {
        return processedDate;
    }

    public void setProcessedDate(Date processedDate) {
        this.processedDate = processedDate;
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
        return "Claim{" +
               "id=" + id +
               ", claimNumber='" + claimNumber + '\'' +
               ", policyId=" + policyId +
               ", userId=" + userId +
               ", serviceDate=" + serviceDate +
               ", providerName='" + providerName + '\'' +
               ", diagnosisCode='" + diagnosisCode + '\'' +
               ", procedureCode='" + procedureCode + '\'' +
               ", claimAmount=" + claimAmount +
               ", approvedAmount=" + approvedAmount +
               ", status='" + status + '\'' +
               ", denialReason='" + denialReason + '\'' +
               ", submissionDate=" + submissionDate +
               ", processedDate=" + processedDate +
               ", createdAt=" + createdAt +
               ", updatedAt=" + updatedAt +
               '}';
    }
}
