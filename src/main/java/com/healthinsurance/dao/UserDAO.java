package com.healthinsurance.dao;

import com.healthinsurance.model.User;
import java.util.List;

/**
 * Data Access Object interface for User entity.
 * This interface defines the standard operations to be performed on the User model.
 */
public interface UserDAO {
    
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
     * Save a new user to the database.
     *
     * @param user the user to save
     * @return the saved user with ID populated
     */
    User save(User user);
    
    /**
     * Update an existing user in the database.
     *
     * @param user the user to update
     * @return true if successful, false otherwise
     */
    boolean update(User user);
    
    /**
     * Delete a user from the database.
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
