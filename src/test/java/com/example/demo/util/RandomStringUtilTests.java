package com.example.demo.util;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.regex.Pattern;

import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


class RandomStringUtilTests {
    private static Logger log = LoggerFactory.getLogger(RandomStringUtilTests.class);

    private static final Pattern ALPHANUMERIC = Pattern.compile("^[A-Za-z0-9]+$");

    @Test
    void generatesRequestedLength() {
        String value = RandomStringUtil.generate(32);
        assertThat(value).hasSize(32);
        assertThat(ALPHANUMERIC.matcher(value).matches()).isTrue();
    }

    @RepeatedTest(3)
    void producesDifferentValuesMostOfTheTime() {
        String first = RandomStringUtil.generate(16);
        String second = RandomStringUtil.generate(16);
        log.info("first: {}, second: {}", first, second);
        assertThat(first).isNotEqualTo(second);
        log.info("Another one {}", RandomStringUtil.generate(5));
    }

    @Test
    void rejectsNonPositiveLengths() {
        assertThatThrownBy(() -> RandomStringUtil.generate(0))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> RandomStringUtil.generate(-5))
            .isInstanceOf(IllegalArgumentException.class);
    }
}
