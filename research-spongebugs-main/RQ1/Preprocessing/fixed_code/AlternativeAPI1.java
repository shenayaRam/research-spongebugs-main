package com.sorald;

public class AlternativeAPI1 {

    private AlternativeAPI1() {
        throw new RuntimeException("This is a private constructor. Please use getInstance.");
    }

    public static void test(Integer... args) {
        System.out.println("OK");
    }
}