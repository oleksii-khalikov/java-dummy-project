package org.example;

import java.math.BigInteger;

public class Fibonacci {
    public BigInteger calculate(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("'n' must not be negative");
        }

        BigInteger current = BigInteger.ZERO;
        BigInteger next = BigInteger.ONE;
        for (int i = 0; i < n; i++) {
            BigInteger sum = current.add(next);
            current = next;
            next = sum;
        }
        return current;
    }
}
