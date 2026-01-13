package com.authentication.security;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for PasswordHasher
 */
public class PasswordHasherTest {

    @Test
    public void testHashPassword() throws SecurityException {
        String password = "TestPassword123!";
        String hash = PasswordHasher.hashPassword(password);
        
        assertNotNull(hash);
        assertTrue(hash.contains(":"));
    }

    @Test
    public void testVerifyPasswordCorrect() throws SecurityException {
        String password = "TestPassword123!";
        String hash = PasswordHasher.hashPassword(password);
        
        assertTrue(PasswordHasher.verifyPassword(password, hash));
    }

    @Test
    public void testVerifyPasswordIncorrect() throws SecurityException {
        String password = "TestPassword123!";
        String hash = PasswordHasher.hashPassword(password);
        
        assertFalse(PasswordHasher.verifyPassword("WrongPassword", hash));
    }

    @Test
    public void testDifferentHashesSamePassword() throws SecurityException {
        String password = "TestPassword123!";
        String hash1 = PasswordHasher.hashPassword(password);
        String hash2 = PasswordHasher.hashPassword(password);
        
        assertNotEquals(hash1, hash2); // Different hashes due to different salts
        assertTrue(PasswordHasher.verifyPassword(password, hash1));
        assertTrue(PasswordHasher.verifyPassword(password, hash2));
    }
}
