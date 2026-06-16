package com.sorald;

import java.util.function.IntUnaryOperator;

class C227416 {
    private C227416() {

        // Code smells detected: The constructor is private and should not be public, as it hides the implicit public one.

        // The method `inc2` takes an integer value, increments it by 1, and prints the result.
    }

    public static int inc2(int val) {
        System.out.println("inc called: " + val);
        return val + 1;
    }
}


This code includes a private constructor to hide the implicit public one. The method `inc2` takes an integer value, increments it by 1, and prints the result.