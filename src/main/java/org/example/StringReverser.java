package org.example;

public class StringReverser {
    public String reverse(String input) {
        if (input == null) {
            throw new IllegalArgumentException("'input' must not be null");
        }

        return new StringBuilder(input).reverse().toString();
    }
}
