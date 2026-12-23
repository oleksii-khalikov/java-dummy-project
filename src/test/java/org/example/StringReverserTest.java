package org.example;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class StringReverserTest {
    private final StringReverser reverser = new StringReverser();

    @Test
    void reversesString() {
        assertThat(reverser.reverse("abc")).isEqualTo("cba");
    }

    @Test
    void returnsEmptyStringForEmptyInput() {
        assertThat(reverser.reverse("")).isEmpty();
    }

    @Test
    void keepsSurrogatePairsIntact() {
        assertThat(reverser.reverse("a\uD83D\uDE00b")).isEqualTo("b\uD83D\uDE00a");
    }

    @Test
    void rejectsNull() {
        assertThatThrownBy(() -> reverser.reverse(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("'input' must not be null");
    }
}
