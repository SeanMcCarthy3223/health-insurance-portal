package com.healthinsurance.model;

import java.util.Date;

/**
 * Represents a payment in the system.
 * This class encapsulates all details related to premium payments for policies.
 */
public class Payment {
    private int id;
    private int policyId; // Foreign key to Policy
    private int userId; // Foreign key to User
    private String paymentNumber;
    private double amount;
    private Date paymentDate;
    private String paymentMethod; // e.g., "CREDIT_CARD", "BANK_TRANSFER", "CHECK"
    private String status; // e.g., "PENDING", "COMPLETED", "FAILED"
    private String transactionId;
    private Date createdAt;
    private Date updatedAt;

    // Constructors
    public Payment() {}

    public Payment(int id, int policyId, int userId, String paymentNumber, double amount,
                  Date paymentDate, String paymentMethod, String status, String transactionId,
                  Date createdAt, Date updatedAt) {
        this.id = id;
        this.policyId = policyId;
        this.userId = userId;
        this.paymentNumber = paymentNumber;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod;
        this.status = status;
        this.transactionId = transactionId;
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

    public String getPaymentNumber() {
        return paymentNumber;
    }

    public void setPaymentNumber(String paymentNumber) {
        this.paymentNumber = paymentNumber;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Date getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(Date paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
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
        return "Payment{" +
               "id=" + id +
               ", policyId=" + policyId +
               ", userId=" + userId +
               ", paymentNumber='" + paymentNumber + '\'' +
               ", amount=" + amount +
               ", paymentDate=" + paymentDate +
               ", paymentMethod='" + paymentMethod + '\'' +
               ", status='" + status + '\'' +
               ", transactionId='" + transactionId + '\'' +
               ", createdAt=" + createdAt +
               ", updatedAt=" + updatedAt +
               '}';
    }
}
