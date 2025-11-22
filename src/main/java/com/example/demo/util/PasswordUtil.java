package com.example.demo.util;

public class PasswordUtil {
    private static final int PASSWORD_SALT_LEN = 5;
    private static final int PASSWORD_CORE_LEN = 16;
    private static final int PASSWORD_LENGTH = PASSWORD_SALT_LEN+1+PASSWORD_CORE_LEN;
    private PasswordUtil() {}

    public static String generateRandomPassword() {
        return "%s.%s".formatted(RandomStringUtil.generate(PASSWORD_SALT_LEN), RandomStringUtil.generate(PASSWORD_CORE_LEN));
    }

    public static String hashPassword(String password) {
        if (password == null || password.length() != PASSWORD_LENGTH) {
            throw new IllegalArgumentException("Invalid password");
        }
        String salt = password.substring(0, PASSWORD_SALT_LEN);
        String core = password.substring(PASSWORD_SALT_LEN+1);
        return ShaUtil.hashWithSalt(core, salt);
    }
}
