package com.sorald;

public class C101107 {

    private C101107() {
        // Prevent instantiation
    }

    public static int count(String string, String substr) {
        return (string.length() - string.replaceAll(substr, "").length()) / substr.length();
    }
}