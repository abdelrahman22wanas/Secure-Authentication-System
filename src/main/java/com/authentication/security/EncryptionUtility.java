package com.authentication.security;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.security.SecureRandom;
import java.util.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Encryption utility for optional data encryption
 * Uses AES-256 for symmetric encryption
 */
public class EncryptionUtility {
    private static final Logger logger = LoggerFactory.getLogger(EncryptionUtility.class);
    private static final String ALGORITHM = "AES";
    private static final int KEY_SIZE = 256;

    /**
     * Generates a new AES-256 encryption key
     * 
     * @return Base64-encoded key string
     * @throws SecurityException if key generation fails
     */
    public static String generateKey() throws SecurityException {
        try {
            KeyGenerator keyGen = KeyGenerator.getInstance(ALGORITHM);
            keyGen.init(KEY_SIZE, new SecureRandom());
            SecretKey secretKey = keyGen.generateKey();
            String encodedKey = Base64.getEncoder().encodeToString(secretKey.getEncoded());
            logger.debug("Encryption key generated successfully");
            return encodedKey;
        } catch (Exception e) {
            logger.error("Error generating encryption key", e);
            throw new SecurityException("Failed to generate encryption key", e);
        }
    }

    /**
     * Encrypts data using AES-256
     * 
     * @param plaintext the data to encrypt
     * @param encodedKey Base64-encoded encryption key
     * @return Base64-encoded encrypted data
     * @throws SecurityException if encryption fails
     */
    public static String encrypt(String plaintext, String encodedKey) throws SecurityException {
        try {
            byte[] decodedKey = Base64.getDecoder().decode(encodedKey);
            SecretKey originalKey = new SecretKeySpec(decodedKey, 0, decodedKey.length, ALGORITHM);

            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(Cipher.ENCRYPT_MODE, originalKey);

            byte[] encrypted = cipher.doFinal(plaintext.getBytes());
            String encryptedData = Base64.getEncoder().encodeToString(encrypted);
            logger.debug("Data encrypted successfully");
            return encryptedData;
        } catch (Exception e) {
            logger.error("Error encrypting data", e);
            throw new SecurityException("Failed to encrypt data", e);
        }
    }

    /**
     * Decrypts data using AES-256
     * 
     * @param encryptedData Base64-encoded encrypted data
     * @param encodedKey Base64-encoded encryption key
     * @return decrypted plaintext
     * @throws SecurityException if decryption fails
     */
    public static String decrypt(String encryptedData, String encodedKey) throws SecurityException {
        try {
            byte[] decodedKey = Base64.getDecoder().decode(encodedKey);
            SecretKey originalKey = new SecretKeySpec(decodedKey, 0, decodedKey.length, ALGORITHM);

            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(Cipher.DECRYPT_MODE, originalKey);

            byte[] encrypted = Base64.getDecoder().decode(encryptedData);
            byte[] decrypted = cipher.doFinal(encrypted);
            String decryptedData = new String(decrypted);
            logger.debug("Data decrypted successfully");
            return decryptedData;
        } catch (Exception e) {
            logger.error("Error decrypting data", e);
            throw new SecurityException("Failed to decrypt data", e);
        }
    }
}
