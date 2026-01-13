package com.authentication.security;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for EncryptionUtility
 */
public class EncryptionUtilityTest {

    @Test
    public void testKeyGeneration() throws SecurityException {
        String key = EncryptionUtility.generateKey();
        assertNotNull(key);
        assertFalse(key.isEmpty());
    }

    @Test
    public void testEncryptDecrypt() throws SecurityException {
        String key = EncryptionUtility.generateKey();
        String plaintext = "Sensitive Data";
        
        String encrypted = EncryptionUtility.encrypt(plaintext, key);
        assertNotNull(encrypted);
        assertNotEquals(plaintext, encrypted);
        
        String decrypted = EncryptionUtility.decrypt(encrypted, key);
        assertEquals(plaintext, decrypted);
    }

    @Test
    public void testDifferentKeysProduceDifferentCiphertexts() throws SecurityException {
        String key1 = EncryptionUtility.generateKey();
        String key2 = EncryptionUtility.generateKey();
        String plaintext = "Test Data";
        
        String encrypted1 = EncryptionUtility.encrypt(plaintext, key1);
        String encrypted2 = EncryptionUtility.encrypt(plaintext, key2);
        
        assertNotEquals(encrypted1, encrypted2);
    }
}
