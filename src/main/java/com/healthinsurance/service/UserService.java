package com.healthinsurance.service;

import com.healthinsurance.model.User;
import java.util.List;

/**
 * Service interface for User-related operations.
 * This interface defines the business operations related to User entities.
 */
public interface UserService {
    
    /**
     * Find a user by their ID.
     *
     * @param id the user ID
     * @return the user if found, null otherwise
     */
    User findById(int id);
    
    /**
     * Find a user by their username.
     *
     * @param username the username
     * @return the user if found, null otherwise
     */
    User findByUsername(String username);
    
    /**
     * Find a user by their email.
     *
     * @param email the email address
     * @return the user if found, null otherwise
     */
    User findByEmail(String email);
    
    /**
     * Get all users in the system.
     *
     * @return a list of all users
     */
    List<User> findAll();
    
    /**
     * Register a new user in the system.
     *
     * @param user the user to register
     * @param password the plain text password (will be hashed before storage)
     * @return the registered user with ID populated
     */
    User register(User user, String password);
    
    /**
     * Update an existing user in the system.
     *
     * @param user the user to update
     * @return true if successful, false otherwise
     */
    boolean update(User user);
    
    /**
     * Change a user's password.
     *
     * @param userId the ID of the user
     * @param oldPassword the current password
     * @param newPassword the new password
     * @return true if successful, false otherwise
     */
    boolean changePassword(int userId, String oldPassword, String newPassword);
    
    /**
     * Authenticate a user with username and password.
     *
     * @param username the username
     * @param password the password
     * @return the authenticated user if successful, null otherwise
     */
    User authenticate(String username, String password);
    
    /**
     * Delete a user from the system.
     *
     * @param id the ID of the user to delete
     * @return true if successful, false otherwise
     */
    boolean delete(int id);
    
    /**
     * Find users by their role.
     *
     * @param role the role to search for
     * @return a list of users with the specified role
     */
    List<User> findByRole(String role);
}
