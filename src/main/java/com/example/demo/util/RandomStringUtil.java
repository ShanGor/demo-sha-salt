package com.example.demo.util;

import java.security.SecureRandom;
import java.util.Objects;

/**
 * Utility for generating random alphanumeric strings.
 */
public final class RandomStringUtil {

    private static final char[] ALPHANUM = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789"
        .toCharArray();
    private static final SecureRandom RANDOM = new SecureRandom();

    private RandomStringUtil() {
    }

    /**
     * Generates a random string using characters A-Z, a-z, and 0-9.
     *
     * @param length desired length; must be positive
     * @return random alphanumeric string
     */
    public static String generate(int length) {
        if (length <= 0) {
            throw new IllegalArgumentException("length must be positive");
        }
        StringBuilder builder = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int index = RANDOM.nextInt(ALPHANUM.length);
            builder.append(ALPHANUM[index]);
        }
        return builder.toString();
    }
}
