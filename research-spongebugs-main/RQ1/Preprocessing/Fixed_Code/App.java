package com.sorald;

public class App {

    private static final String GREETING = System.getProperty("greeting", "Hi");

    public static void main(String[] args) {
        System.out.println(GREETING);
    }
}