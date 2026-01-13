package com.authentication.security;

import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * User authentication service
 * Manages user credentials and authentication logic
 */
public class AuthenticationService {
    private static final Logger logger = LoggerFactory.getLogger(AuthenticationService.class);
    private final Map<String, String> users = new HashMap<>();
    private String currentUser = null;

    /**
     * Registers a new user
     * 
     * @param username the username
     * @param password the password to hash
     * @return true if registration successful, false if user already exists
     * @throws SecurityException if password hashing fails
     */
    public boolean registerUser(String username, String password) throws SecurityException {
        if (users.containsKey(username)) {
            logger.warn("Registration failed: username already exists - {}", username);
            return false;
        }

        String passwordHash = PasswordHasher.hashPassword(password);
        users.put(username, passwordHash);
        logger.info("User registered successfully: {}", username);
        return true;
    }

    /**
     * Authenticates a user
     * 
     * @param username the username
     * @param password the password to verify
     * @return true if authentication successful, false otherwise
     * @throws SecurityException if password verification fails
     */
    public boolean authenticateUser(String username, String password) throws SecurityException {
        if (!users.containsKey(username)) {
            logger.warn("Authentication failed: user not found - {}", username);
            return false;
        }

        String storedHash = users.get(username);
        boolean authenticated = PasswordHasher.verifyPassword(password, storedHash);

        if (authenticated) {
            currentUser = username;
            logger.info("User authenticated successfully: {}", username);
        } else {
            logger.warn("Authentication failed: invalid password - {}", username);
        }

        return authenticated;
    }

    /**
     * Gets the currently authenticated user
     */
    public String getCurrentUser() {
        return currentUser;
    }

    /**
     * Checks if a user is currently authenticated
     */
    public boolean isAuthenticated() {
        return currentUser != null;
    }

    /**
     * Logs out the current user
     */
    public void logout() {
        logger.info("User logged out: {}", currentUser);
        currentUser = null;
    }

    /**
     * Changes a user's password
     */
    public boolean changePassword(String username, String oldPassword, String newPassword) throws SecurityException {
        if (!users.containsKey(username)) {
            logger.warn("Password change failed: user not found - {}", username);
            return false;
        }

        String storedHash = users.get(username);
        if (!PasswordHasher.verifyPassword(oldPassword, storedHash)) {
            logger.warn("Password change failed: invalid old password - {}", username);
            return false;
        }

        String newHash = PasswordHasher.hashPassword(newPassword);
        users.put(username, newHash);
        logger.info("Password changed successfully for user: {}", username);
        return true;
    }
}
