package com.ecommerce.util;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

public class Hash {
    private Hash() {
        // Prevent instantiation
    }

    public static Hash getInstance() {
        return new Hash();
    }

    private static byte[] getSalt() {
        SecureRandom sr = new SecureRandom();
        byte[] salt = new byte[16];
        sr.nextBytes(salt);
        return salt;
    }

    public static String hashPassword(String password, byte[] salt) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        md.update(salt); // Add salt

        byte[] hashedPassword = md.digest(password.getBytes());

        // Encode salt and hash as Base64
        String encodedSalt = Base64.getEncoder().encodeToString(salt);
        String encodedHash = Base64.getEncoder().encodeToString(hashedPassword);

        // Combine both with colon separator
        return encodedSalt + ":" + encodedHash;
    }

    public static boolean verifyPassword(String inputPassword, String stored) throws Exception {
        String[] parts = stored.split(":");
        byte[] salt = Base64.getDecoder().decode(parts[0]);
        String storedHash = parts[1];

        String hashOfInput = hashPassword(inputPassword, salt).split(":")[1];
        return hashOfInput.equals(storedHash);
    }
}
