package com.sorald;

public class App {

    private static final String GREETING = System.getProperty("greeting", "Hi");

    public static void main(String[] args) {
        int x; // <start issue> Remove unused local variable.
        System.out.println(GREETING);
    }
}