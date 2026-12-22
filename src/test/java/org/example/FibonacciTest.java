package org.example;

import org.junit.jupiter.api.Test;

import java.math.BigInteger;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FibonacciTest {
    private final Fibonacci fibonacci = new Fibonacci();

    @Test
    void returnsFirstNumbersOfSequence() {
        int[] expected = {0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55};

        for (int n = 0; n < expected.length; n++) {
            assertThat(fibonacci.calculate(n)).isEqualTo(BigInteger.valueOf(expected[n]));
        }
    }

    @Test
    void returnsExactValueBeyondLongRange() {
        assertThat(fibonacci.calculate(93)).isEqualTo(new BigInteger("12200160415121876738"));
        assertThat(fibonacci.calculate(100)).isEqualTo(new BigInteger("354224848179261915075"));
    }

    @Test
    void rejectsNegativeIndex() {
        assertThatThrownBy(() -> fibonacci.calculate(-1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("'n' must not be negative");
    }
}
