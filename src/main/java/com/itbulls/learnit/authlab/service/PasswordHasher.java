package com.itbulls.learnit.authlab.service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/**
 * Simple SHA-256 password hasher for the lab.
 * NOTE: In real systems, use bcrypt/argon2 with salt!
 */
public class PasswordHasher {

    public String hash(String raw) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(raw.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder(bytes.length * 2);
            for (byte b : bytes) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) {
            throw new IllegalStateException("Hashing failed", e);
        }
    }
}