package com.authentication.security;

import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.MessageDigest;
import java.util.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Password hashing utility using PBKDF2 algorithm implementation
 */
public class PasswordHasher {
    private static final Logger logger = LoggerFactory.getLogger(PasswordHasher.class);
    private static final int ITERATIONS = 65536;
    private static final int KEY_LENGTH = 256 / 8; // 32 bytes
    private static final int SALT_LENGTH = 32;

    /**
     * Hashes a password using PBKDF2 with a random salt
     * 
     * @param password the password to hash
     * @return a string containing salt and hash in the format: salt:hash
     * @throws SecurityException if hashing fails
     */
    public static String hashPassword(String password) throws SecurityException {
        try {
            byte[] salt = generateSalt();
            byte[] hash = pbkdf2(password, salt, ITERATIONS, KEY_LENGTH);
            
            String saltBase64 = Base64.getEncoder().encodeToString(salt);
            String hashBase64 = Base64.getEncoder().encodeToString(hash);
            
            logger.debug("Password hashed successfully");
            return saltBase64 + ":" + hashBase64;
        } catch (NoSuchAlgorithmException e) {
            logger.error("Error hashing password", e);
            throw new SecurityException("Failed to hash password", e);
        }
    }

    /**
     * Verifies a password against a stored hash
     * 
     * @param password the password to verify
     * @param storedHash the stored hash in the format: salt:hash
     * @return true if password matches, false otherwise
     * @throws SecurityException if verification fails
     */
    public static boolean verifyPassword(String password, String storedHash) throws SecurityException {
        try {
            String[] parts = storedHash.split(":");
            if (parts.length != 2) {
                throw new SecurityException("Invalid hash format");
            }
            
            byte[] salt = Base64.getDecoder().decode(parts[0]);
            byte[] storedDerivedKey = Base64.getDecoder().decode(parts[1]);
            
            byte[] derivedKey = pbkdf2(password, salt, ITERATIONS, KEY_LENGTH);
            
            boolean matches = constantTimeEquals(derivedKey, storedDerivedKey);
            logger.debug("Password verification completed: {}", matches);
            return matches;
        } catch (IllegalArgumentException e) {
            logger.error("Error verifying password - invalid base64", e);
            throw new SecurityException("Failed to verify password", e);
        } catch (NoSuchAlgorithmException e) {
            logger.error("Error verifying password", e);
            throw new SecurityException("Failed to verify password", e);
        }
    }

    /**
     * Generates a random salt
     */
    private static byte[] generateSalt() {
        byte[] salt = new byte[SALT_LENGTH];
        SecureRandom random = new SecureRandom();
        random.nextBytes(salt);
        return salt;
    }

    /**
     * PBKDF2 implementation using HmacSHA256
     */
    private static byte[] pbkdf2(String password, byte[] salt, int iterations, int keyLength)
            throws NoSuchAlgorithmException {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] key = password.getBytes();
        
        // Initialize HMAC key with password
        byte[] result = new byte[keyLength];
        int blockSize = 32; // SHA-256 output size
        int blocks = (keyLength + blockSize - 1) / blockSize;
        
        for (int block = 1; block <= blocks; block++) {
            byte[] blockResult = computeBlock(key, salt, iterations, block, digest);
            int copyLength = Math.min(blockSize, keyLength - (block - 1) * blockSize);
            System.arraycopy(blockResult, 0, result, (block - 1) * blockSize, copyLength);
        }
        
        return result;
    }

    /**
     * Computes a single block for PBKDF2
     */
    private static byte[] computeBlock(byte[] key, byte[] salt, int iterations, int blockIndex, MessageDigest digest)
            throws NoSuchAlgorithmException {
        byte[] result = hmacSha256(key, concatenate(salt, intToBytes(blockIndex)));
        byte[] u = new byte[result.length];
        System.arraycopy(result, 0, u, 0, result.length);
        
        for (int i = 1; i < iterations; i++) {
            u = hmacSha256(key, u);
            for (int j = 0; j < result.length; j++) {
                result[j] ^= u[j];
            }
        }
        
        return result;
    }

    /**
     * HMAC-SHA256 implementation
     */
    private static byte[] hmacSha256(byte[] key, byte[] message) throws NoSuchAlgorithmException {
        int blockSize = 64; // SHA-256 block size
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        
        if (key.length > blockSize) {
            key = digest.digest(key);
            digest.reset();
        }
        
        byte[] paddedKey = new byte[blockSize];
        System.arraycopy(key, 0, paddedKey, 0, key.length);
        
        // XOR with ipad
        byte[] ipadKey = new byte[blockSize];
        for (int i = 0; i < blockSize; i++) {
            ipadKey[i] = (byte) (paddedKey[i] ^ 0x36);
        }
        
        // XOR with opad
        byte[] opadKey = new byte[blockSize];
        for (int i = 0; i < blockSize; i++) {
            opadKey[i] = (byte) (paddedKey[i] ^ 0x5c);
        }
        
        digest.update(ipadKey);
        digest.update(message);
        byte[] innerHash = digest.digest();
        
        digest.reset();
        digest.update(opadKey);
        digest.update(innerHash);
        return digest.digest();
    }

    /**
     * Concatenates two byte arrays
     */
    private static byte[] concatenate(byte[] array1, byte[] array2) {
        byte[] result = new byte[array1.length + array2.length];
        System.arraycopy(array1, 0, result, 0, array1.length);
        System.arraycopy(array2, 0, result, array1.length, array2.length);
        return result;
    }

    /**
     * Converts an integer to 4 bytes (big-endian)
     */
    private static byte[] intToBytes(int value) {
        return new byte[]{
            (byte) ((value >> 24) & 0xff),
            (byte) ((value >> 16) & 0xff),
            (byte) ((value >> 8) & 0xff),
            (byte) (value & 0xff)
        };
    }
    /**
     * Constant-time comparison to prevent timing attacks
     */
    private static boolean constantTimeEquals(byte[] a, byte[] b) {
        if (a.length != b.length) {
            return false;
        }
        
        int result = 0;
        for (int i = 0; i < a.length; i++) {
            result |= a[i] ^ b[i];
        }
        return result == 0;
    }
}
