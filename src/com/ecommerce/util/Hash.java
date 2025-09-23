package com.ecommerce.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

final public class Hash {
    private static final String SALT = "k4dfj99@#sdfjkl23j4k5l6";

    private Hash() {
        // Prevent instantiation
    }
    /**
     * Method to hash a password using SHA-256 with a salt.
     * @param password The password to be hashed
     * @return The hashed password in Base64 format
     * @throws Exception If the hashing algorithm is not found
     */
    public static String hashPassword(String password) throws Exception {
        if(password == null || password.isEmpty()) {
            throw new IllegalArgumentException("Password cannot be null or empty");
        }
        try {
            password = SALT + password;
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(password.getBytes());

            // Convert to Base64 (you can also use hex if you prefer)
            return Base64.getEncoder().encodeToString(hash);

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Method to verify a password against a stored hash.
     * @param inputPassword The password to verify
     * @param stored The stored hashed password
     * @return True if the password matches, false otherwise
     * @throws Exception If the hashing algorithm is not found
     */
    public static boolean verifyPassword(String inputPassword, String stored) throws Exception {
        String salt = "randomUniqueValue";

        String hashOfInput = hashPassword(inputPassword);
        return hashOfInput.equals(stored);
    }
}
