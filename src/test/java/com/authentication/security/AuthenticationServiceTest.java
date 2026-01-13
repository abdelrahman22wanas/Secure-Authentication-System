package com.authentication.security;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for AuthenticationService
 */
public class AuthenticationServiceTest {
    private AuthenticationService authService;

    @Before
    public void setUp() {
        authService = new AuthenticationService();
    }

    @Test
    public void testRegisterUser() throws SecurityException {
        assertTrue(authService.registerUser("testuser", "Password123!"));
        assertFalse(authService.registerUser("testuser", "Password123!")); // Duplicate
    }

    @Test
    public void testAuthenticateUser() throws SecurityException {
        authService.registerUser("testuser", "Password123!");
        assertTrue(authService.authenticateUser("testuser", "Password123!"));
        assertEquals("testuser", authService.getCurrentUser());
    }

    @Test
    public void testAuthenticateUserWrongPassword() throws SecurityException {
        authService.registerUser("testuser", "Password123!");
        assertFalse(authService.authenticateUser("testuser", "WrongPassword"));
        assertNull(authService.getCurrentUser());
    }

    @Test
    public void testAuthenticateNonexistentUser() throws SecurityException {
        assertFalse(authService.authenticateUser("nonexistent", "Password123!"));
    }

    @Test
    public void testLogout() throws SecurityException {
        authService.registerUser("testuser", "Password123!");
        authService.authenticateUser("testuser", "Password123!");
        assertTrue(authService.isAuthenticated());
        
        authService.logout();
        assertFalse(authService.isAuthenticated());
        assertNull(authService.getCurrentUser());
    }

    @Test
    public void testChangePassword() throws SecurityException {
        authService.registerUser("testuser", "OldPassword123!");
        assertTrue(authService.changePassword("testuser", "OldPassword123!", "NewPassword456!"));
        assertTrue(authService.authenticateUser("testuser", "NewPassword456!"));
    }
}
