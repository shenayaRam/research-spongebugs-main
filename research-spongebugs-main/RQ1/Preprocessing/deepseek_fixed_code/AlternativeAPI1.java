package com.sorald;

public class AlternativeAPI1 {
    private AlternativeAPI1() {
        // private constructor to hide the implicit public one
    }
    
    public static void test(Integer... args) {
        System.out.println("OK");
    }
}