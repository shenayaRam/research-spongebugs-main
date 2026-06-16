package com.sorald;
// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C404142 {
    // Private constructor is not allowed in Java.
    private C404142() {
        throw new UnsupportedOperationException("C404142 is an abstract class and cannot be instantiated directly.");
    }

    public static long sumDigits(long i) {
        return i == 0 ? 0 : i % 10 + sumDigits(i / 10);
    }
}