package com.healthinsurance.model;

import java.util.Date;

/**
 * Represents a beneficiary in the system.
 * This class encapsulates all details related to a policy beneficiary.
 */
public class Beneficiary {
    private int id;
    private int policyId; // Foreign key to Policy
    private String firstName;
    private String lastName;
    private Date dateOfBirth;
    private String relationship; // e.g., "SPOUSE", "CHILD", "PARENT"
    private String ssn; // Social Security Number (encrypted/masked in real implementation)
    private Date createdAt;
    private Date updatedAt;

    // Constructors
    public Beneficiary() {}

    public Beneficiary(int id, int policyId, String firstName, String lastName, 
                      Date dateOfBirth, String relationship, String ssn,
                      Date createdAt, Date updatedAt) {
        this.id = id;
        this.policyId = policyId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.relationship = relationship;
        this.ssn = ssn;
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

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getRelationship() {
        return relationship;
    }

    public void setRelationship(String relationship) {
        this.relationship = relationship;
    }

    public String getSsn() {
        return ssn;
    }

    public void setSsn(String ssn) {
        this.ssn = ssn;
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
        return "Beneficiary{" +
               "id=" + id +
               ", policyId=" + policyId +
               ", firstName='" + firstName + '\'' +
               ", lastName='" + lastName + '\'' +
               ", dateOfBirth=" + dateOfBirth +
               ", relationship='" + relationship + '\'' +
               ", ssn='" + ssn + '\'' +
               ", createdAt=" + createdAt +
               ", updatedAt=" + updatedAt +
               '}';
    }
}
