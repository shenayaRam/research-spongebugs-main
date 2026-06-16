package com.sorald;

public class C231170 {
    private C231170() {
        // Private constructor to prevent instantiation.
    }

    public static void myMethod(Object obj) { // Any Object
        if (obj instanceof String) {
            System.out.println("Printing String directly: " + (String) obj);
        } else {
            System.out.println("Printin String by toString(): " + obj.toString());
        }
    }
}