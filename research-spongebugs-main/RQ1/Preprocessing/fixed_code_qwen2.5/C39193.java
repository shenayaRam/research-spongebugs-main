package com.sorald;
public class C39193 {
    private C39193() { // Private constructor to hide the implicit public one
        System.out.println("Private constructor called");
    }

    public static String asterisks(int n) {
        return (n <= 0) ? "" : asterisks(n - 1) + "*";
    }
}