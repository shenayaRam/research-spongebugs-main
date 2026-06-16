package com.sorald;

public class C299787 {
    private C299787() {
        // Private constructor to hide the implicit public one.
    }

    public static final int roundUpToPowerOf10(int x) {
        return (int) Math.pow(10, Math.ceil(Math.log10(x)));
    }
}