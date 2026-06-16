package com.sorald;

public class AlternativeAPI2 {
    // <end issue>

    // Remove the following line from test method: // <start issue>
    public static void test(CharSequence string) throws RuntimeException {
        throw new RuntimeException("Don't call this");
    }

    public AlternativeAPI2() {
        // <end issue>

    // Remove the following line from test method: // <start issue>
    public static void test(Integer args) {
        System.out.println("OK");
    }
}