package com.example.demo.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Objects;

/**
 * Utility for generating salted SHA-256 hashes.
 */
public final class ShaUtil {

    private static final String ALGORITHM = "SHA-256";

    private ShaUtil() {
    }

    /**
     * Generates a hex-encoded SHA-256 hash using the provided salt and value.
     * Salt bytes are applied before the value bytes to keep ordering consistent.
     *
     * @param value plain text to hash
     * @param salt  salt to apply
     * @return hex-encoded hash
     */
    public static String hashWithSalt(String value, String salt) {
        Objects.requireNonNull(value, "value must not be null");
        Objects.requireNonNull(salt, "salt must not be null");

        try {
            MessageDigest digest = MessageDigest.getInstance(ALGORITHM);
            digest.update(salt.getBytes(StandardCharsets.UTF_8));
            byte[] hash = digest.digest(value.getBytes(StandardCharsets.UTF_8));
            return toHex(hash);
        } catch (NoSuchAlgorithmException ex) {
            throw new IllegalStateException("SHA-256 algorithm not available", ex);
        }
    }

    private static String toHex(byte[] data) {
        StringBuilder builder = new StringBuilder(data.length * 2);
        for (byte b : data) {
            builder.append(String.format("%02x", b));
        }
        return builder.toString();
    }
}
