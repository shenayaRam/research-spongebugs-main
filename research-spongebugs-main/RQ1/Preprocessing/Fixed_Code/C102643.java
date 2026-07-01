package com.sorald;

public class C102643 {

    private C102643() {
        // Prevent instantiation
    }

    public static int compare(long x, long y) {
        return (x < y) ? -1 : ((x == y) ? 0 : 1);
    }
}