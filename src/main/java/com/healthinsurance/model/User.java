package com.healthinsurance.model;

import java.util.Date;

/**
 * Represents a User in the system.
 */
public class User {
    private int id;
    private String username;
    private String passwordHash; // Store hashed password
    private String email;
    private String firstName;
    private String lastName;
    private Date dateOfBirth;
    private String role; // e.g., "ADMIN", "AGENT", "CUSTOMER"
    private Date createdAt;
    private Date updatedAt;

    // Constructors
    public User() {}

    public User(int id, String username, String passwordHash, String email, String firstName, String lastName, Date dateOfBirth, String role, Date createdAt, Date updatedAt) {
        this.id = id;
        this.username = username;
        this.passwordHash = passwordHash;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.role = role;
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

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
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
        return "User{" +
               "id=" + id +
               ", username=\'" + username + "\'" +
               ", email=\'" + email + "\'" +
               ", firstName=\'" + firstName + "\'" +
               ", lastName=\'" + lastName + "\'" +
               ", dateOfBirth=" + dateOfBirth +
               ", role=\'" + role + "\'" +
               ", createdAt=" + createdAt +
               ", updatedAt=" + updatedAt +
               '}';
    }
}
