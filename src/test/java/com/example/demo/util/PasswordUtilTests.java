package com.example.demo.util;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class PasswordUtilTests {

    @Test
    void generateRandomPasswordReturnsExpectedFormatAndLength() {
        String password = PasswordUtil.generateRandomPassword();
        // Expected format: 5 chars + "." + 16 chars
        assertThat(password).hasSize(5 + 1 + 16);
        assertThat(password.charAt(5)).isEqualTo('.');
        assertThat(password.substring(0, 5)).matches("[A-Za-z0-9]{5}");
        assertThat(password.substring(6)).matches("[A-Za-z0-9]{16}");
    }

    @Test
    void hashPasswordUsesSaltPrefix() {
        String salt = "abcde";
        String core = "ABCDEFGHIJKLMNOP";
        String password = salt + "." + core;

        String result = PasswordUtil.hashPassword(password);

        // Should match direct hashing with the same salt and core
        assertThat(result).isEqualTo(ShaUtil.hashWithSalt(core, salt));

        assertThat(PasswordUtil.hashPassword("12345-ABCDEFGHIJKLMNOP")).isEqualTo(PasswordUtil.hashPassword("12345.ABCDEFGHIJKLMNOP"));
    }

    @Test
    void hashPasswordRejectsInvalidInputs() {
        assertThatThrownBy(() -> PasswordUtil.hashPassword(null))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> PasswordUtil.hashPassword("short"))
            .isInstanceOf(IllegalArgumentException.class);
    }
}
