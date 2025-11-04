package com.michaelsemera.budgetsphere;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.util.Base64;

/**
 * Security service for password hashing and encryption
 * Uses PBKDF2 with HMAC-SHA256 for secure password storage
 * 
 * @author Michael Semera
 */
public class SecurityService {
    
    private static final int ITERATIONS = 65536;
    private static final int KEY_LENGTH = 256;
    private static final String ALGORITHM = "PBKDF2WithHmacSHA256";
    private static final int SALT_LENGTH = 16;
    
    private final SecureRandom random;
    
    public SecurityService() {
        this.random = new SecureRandom();
    }
    
    /**
     * Hash a password using PBKDF2
     * 
     * @param password Plain text password
     * @return Hashed password with salt (format: salt$hash)
     */
    public String hashPassword(String password) {
        try {
            // Generate random salt
            byte[] salt = new byte[SALT_LENGTH];
            random.nextBytes(salt);
            
            // Hash password
            byte[] hash = pbkdf2(password.toCharArray(), salt);
            
            // Encode salt and hash to Base64
            String saltBase64 = Base64.getEncoder().encodeToString(salt);
            String hashBase64 = Base64.getEncoder().encodeToString(hash);
            
            // Store as salt$hash
            return saltBase64 + "$" + hashBase64;
            
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            throw new RuntimeException("Error hashing password", e);
        }
    }
    
    /**
     * Verify a password against a stored hash
     * 
     * @param password Plain text password to verify
     * @param storedHash Stored hash (format: salt$hash)
     * @return true if password matches, false otherwise
     */
    public boolean verifyPassword(String password, String storedHash) {
        try {
            // Split stored hash into salt and hash
            String[] parts = storedHash.split("\\$");
            if (parts.length != 2) {
                return false;
            }
            
            byte[] salt = Base64.getDecoder().decode(parts[0]);
            byte[] expectedHash = Base64.getDecoder().decode(parts[1]);
            
            // Hash the provided password with the same salt
            byte[] actualHash = pbkdf2(password.toCharArray(), salt);
            
            // Compare hashes
            return slowEquals(expectedHash, actualHash);
            
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * PBKDF2 hashing implementation
     * 
     * @param password Password characters
     * @param salt Salt bytes
     * @return Hashed password bytes
     */
    private byte[] pbkdf2(char[] password, byte[] salt) 
            throws NoSuchAlgorithmException, InvalidKeySpecException {
        KeySpec spec = new PBEKeySpec(password, salt, ITERATIONS, KEY_LENGTH);
        SecretKeyFactory factory = SecretKeyFactory.getInstance(ALGORITHM);
        return factory.generateSecret(spec).getEncoded();
    }
    
    /**
     * Constant-time comparison to prevent timing attacks
     * 
     * @param a First byte array
     * @param b Second byte array
     * @return true if arrays are equal
     */
    private boolean slowEquals(byte[] a, byte[] b) {
        int diff = a.length ^ b.length;
        for (int i = 0; i < a.length && i < b.length; i++) {
            diff |= a[i] ^ b[i];
        }
        return diff == 0;
    }
    
    /**
     * Generate a secure random token (for session management, etc.)
     * 
     * @param length Token length in bytes
     * @return Base64-encoded random token
     */
    public String generateSecureToken(int length) {
        byte[] token = new byte[length];
        random.nextBytes(token);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(token);
    }
    
    /**
     * Mask sensitive data for display (e.g., account numbers)
     * 
     * @param data Data to mask
     * @param visibleChars Number of characters to keep visible at the end
     * @return Masked string
     */
    public String maskSensitiveData(String data, int visibleChars) {
        if (data == null || data.length() <= visibleChars) {
            return data;
        }
        
        int maskLength = data.length() - visibleChars;
        return "*".repeat(maskLength) + data.substring(maskLength);
    }
}