package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ClientTest {
    @Mock
    private Service service;

    @InjectMocks
    private Client client;

    @Test
    void greetingIsUpperCaseForEvenNameLength() {
        when(service.isEven(4)).thenReturn(true);

        assertThat(client.greeting("John")).isEqualTo("HELLO, JOHN");
    }

    @Test
    void greetingKeepsCaseForOddNameLength() {
        when(service.isEven(5)).thenReturn(false);

        assertThat(client.greeting("Alice")).isEqualTo("Hello, Alice");
    }

    @Test
    void greetingRejectsNullName() {
        assertThatThrownBy(() -> client.greeting(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("'name' must not be null or empty");

        verifyNoInteractions(service);
    }

    @Test
    void greetingRejectsEmptyName() {
        assertThatThrownBy(() -> client.greeting(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("'name' must not be null or empty");

        verifyNoInteractions(service);
    }
}
