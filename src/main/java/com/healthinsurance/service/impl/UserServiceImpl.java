package com.healthinsurance.service.impl;

import com.healthinsurance.dao.UserDAO;
import com.healthinsurance.model.User;
import com.healthinsurance.service.UserService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mindrot.jbcrypt.BCrypt;

import java.util.Date;
import java.util.List;

/**
 * Implementation of the UserService interface.
 * This class provides the business logic for User-related operations.
 */
public class UserServiceImpl implements UserService {
    
    private static final Logger logger = LogManager.getLogger(UserServiceImpl.class);
    private final UserDAO userDAO;
    
    /**
     * Constructor with dependency injection.
     * 
     * @param userDAO the UserDAO implementation
     */
    public UserServiceImpl(UserDAO userDAO) {
        this.userDAO = userDAO;
    }
    
    /**
     * Find a user by their ID.
     *
     * @param id the user ID
     * @return the user if found, null otherwise
     */
    @Override
    public User findById(int id) {
        logger.debug("Finding user by ID: {}", id);
        return userDAO.findById(id);
    }
    
    /**
     * Find a user by their username.
     *
     * @param username the username
     * @return the user if found, null otherwise
     */
    @Override
    public User findByUsername(String username) {
        logger.debug("Finding user by username: {}", username);
        return userDAO.findByUsername(username);
    }
    
    /**
     * Find a user by their email.
     *
     * @param email the email address
     * @return the user if found, null otherwise
     */
    @Override
    public User findByEmail(String email) {
        logger.debug("Finding user by email: {}", email);
        return userDAO.findByEmail(email);
    }
    
    /**
     * Get all users in the system.
     *
     * @return a list of all users
     */
    @Override
    public List<User> findAll() {
        logger.debug("Finding all users");
        return userDAO.findAll();
    }
    
    /**
     * Register a new user in the system.
     *
     * @param user the user to register
     * @param password the plain text password (will be hashed before storage)
     * @return the registered user with ID populated
     */
    @Override
    public User register(User user, String password) {
        logger.debug("Registering new user: {}", user.getUsername());
        
        // Check if username already exists
        if (userDAO.findByUsername(user.getUsername()) != null) {
            logger.warn("Username already exists: {}", user.getUsername());
            return null;
        }
        
        // Check if email already exists
        if (userDAO.findByEmail(user.getEmail()) != null) {
            logger.warn("Email already exists: {}", user.getEmail());
            return null;
        }
        
        // Hash the password
        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());
        user.setPasswordHash(hashedPassword);
        
        // Set timestamps
        Date now = new Date();
        user.setCreatedAt(now);
        user.setUpdatedAt(now);
        
        // Save the user
        return userDAO.save(user);
    }
    
    /**
     * Update an existing user in the system.
     *
     * @param user the user to update
     * @return true if successful, false otherwise
     */
    @Override
    public boolean update(User user) {
        logger.debug("Updating user: {}", user.getId());
        
        // Check if user exists
        User existingUser = userDAO.findById(user.getId());
        if (existingUser == null) {
            logger.warn("User not found for update: {}", user.getId());
            return false;
        }
        
        // Check if username is being changed and if it's already taken
        if (!existingUser.getUsername().equals(user.getUsername()) && 
            userDAO.findByUsername(user.getUsername()) != null) {
            logger.warn("Cannot update user, username already exists: {}", user.getUsername());
            return false;
        }
        
        // Check if email is being changed and if it's already taken
        if (!existingUser.getEmail().equals(user.getEmail()) && 
            userDAO.findByEmail(user.getEmail()) != null) {
            logger.warn("Cannot update user, email already exists: {}", user.getEmail());
            return false;
        }
        
        // Preserve the password hash if not being updated
        if (user.getPasswordHash() == null || user.getPasswordHash().isEmpty()) {
            user.setPasswordHash(existingUser.getPasswordHash());
        }
        
        // Update timestamp
        user.setUpdatedAt(new Date());
        
        // Update the user
        return userDAO.update(user);
    }
    
    /**
     * Change a user's password.
     *
     * @param userId the ID of the user
     * @param oldPassword the current password
     * @param newPassword the new password
     * @return true if successful, false otherwise
     */
    @Override
    public boolean changePassword(int userId, String oldPassword, String newPassword) {
        logger.debug("Changing password for user: {}", userId);
        
        // Find the user
        User user = userDAO.findById(userId);
        if (user == null) {
            logger.warn("User not found for password change: {}", userId);
            return false;
        }
        
        // Verify the old password
        if (!BCrypt.checkpw(oldPassword, user.getPasswordHash())) {
            logger.warn("Incorrect old password for user: {}", userId);
            return false;
        }
        
        // Hash the new password
        String hashedPassword = BCrypt.hashpw(newPassword, BCrypt.gensalt());
        user.setPasswordHash(hashedPassword);
        
        // Update timestamp
        user.setUpdatedAt(new Date());
        
        // Update the user
        return userDAO.update(user);
    }
    
    /**
     * Authenticate a user with username and password.
     *
     * @param username the username
     * @param password the password
     * @return the authenticated user if successful, null otherwise
     */
    @Override
    public User authenticate(String username, String password) {
        logger.debug("Authenticating user: {}", username);
        
        // Find the user by username
        User user = userDAO.findByUsername(username);
        if (user == null) {
            logger.warn("User not found for authentication: {}", username);
            return null;
        }
        
        // Verify the password
        if (BCrypt.checkpw(password, user.getPasswordHash())) {
            logger.info("User authenticated successfully: {}", username);
            return user;
        } else {
            logger.warn("Authentication failed for user: {}", username);
            return null;
        }
    }
    
    /**
     * Delete a user from the system.
     *
     * @param id the ID of the user to delete
     * @return true if successful, false otherwise
     */
    @Override
    public boolean delete(int id) {
        logger.debug("Deleting user: {}", id);
        return userDAO.delete(id);
    }
    
    /**
     * Find users by their role.
     *
     * @param role the role to search for
     * @return a list of users with the specified role
     */
    @Override
    public List<User> findByRole(String role) {
        logger.debug("Finding users by role: {}", role);
        return userDAO.findByRole(role);
    }
}
