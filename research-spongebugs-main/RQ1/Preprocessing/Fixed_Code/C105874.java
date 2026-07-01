package com.sorald;

public class C105874 {

    private C105874() {
        // Prevent instantiation
    }

    public static long asLong(String s) {
        return Double.doubleToRawLongBits(Double.parseDouble(s));
    }
}