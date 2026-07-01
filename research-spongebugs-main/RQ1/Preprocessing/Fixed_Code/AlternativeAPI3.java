package com.sorald;

public class AlternativeAPI3 {
    private AlternativeAPI3() {
    }

    public static void test(String string) {
        throw new RuntimeException("Don't call this");
    }

    public static void test(Integer args) {
        System.out.println("OK");
    }
}