package com.sorald;

public class C7738 {

    // Private constructor to hide the implicit public one.
    private C7738() {}

    // Public method to print object and a message
    public static void println(Object obj, String s) {
        System.out.println(obj.getClass().getName() + " > " + s);
    }
}