package com.sorald;

public class C256974 {
    private C256974() {
        // No implementation needed for a private constructor.
    }

    public static boolean isValid(String passwordToValidate) {
        return passwordToValidate.length() >= 8;
    }
}