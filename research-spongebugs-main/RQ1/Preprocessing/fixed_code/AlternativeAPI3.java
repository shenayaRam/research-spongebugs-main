package com.sorald;
private AlternativeAPI3() {
    throw new RuntimeException("Don't call this");
}

public class AlternativeAPI3 {
    public static void test(String string) throws Exception {
        if (string == null || string.isEmpty()) {
            throw new IllegalArgumentException("The string cannot be null or empty");
        }
        // <end issue>
        System.out.println("OK");
    }

    public static void test(Integer args) {
        // <end issue>
        System.out.println("OK");
    }
}