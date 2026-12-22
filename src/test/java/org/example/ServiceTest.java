package org.example;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ServiceTest {
    private final Service service = new Service();

    @Test
    void isEvenReturnsTrueForEvenNumbers() {
        assertThat(service.isEven(2)).isTrue();
        assertThat(service.isEven(0)).isTrue();
        assertThat(service.isEven(-2)).isTrue();
        assertThat(service.isEven(Integer.MIN_VALUE)).isTrue();
    }

    @Test
    void isEvenReturnsFalseForOddNumbers() {
        assertThat(service.isEven(1)).isFalse();
        assertThat(service.isEven(-1)).isFalse();
        assertThat(service.isEven(Integer.MAX_VALUE)).isFalse();
    }
}
