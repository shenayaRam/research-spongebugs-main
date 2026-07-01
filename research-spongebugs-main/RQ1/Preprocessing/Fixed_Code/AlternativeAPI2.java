package com.sorald;

public final class AlternativeAPI2 {
    private AlternativeAPI2() {
    }

    public static void test(CharSequence string) {
        throw new RuntimeException("Don't call this");
    }

    public static void test(Integer args) {
        System.out.println("OK");
    }
}