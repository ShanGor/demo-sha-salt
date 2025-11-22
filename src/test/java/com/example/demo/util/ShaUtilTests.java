package com.example.demo.util;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class ShaUtilTests {

    @Test
    void hashesWithSaltDeterministically() {
        String result = ShaUtil.hashWithSalt("password", "pepper");
        assertThat(result).isEqualTo("4b65d30b048d9eab292a2ea50fd60423d3d5d581a6ed85169b8a0c4f7dd10c00");
    }

    @Test
    void differentSaltChangesHash() {
        String hash1 = ShaUtil.hashWithSalt("password", "pepper");
        String hash2 = ShaUtil.hashWithSalt("password", "salt");
        assertThat(hash1).isNotEqualTo(hash2);
    }

    @Test
    void nullInputsRejected() {
        assertThatThrownBy(() -> ShaUtil.hashWithSalt(null, "salt"))
            .isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> ShaUtil.hashWithSalt("value", null))
            .isInstanceOf(NullPointerException.class);
    }
}
