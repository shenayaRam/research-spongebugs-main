package com.sorald;

public class C105557 {

    private C105557() {
        // Prevent instantiation
    }

    public static String binaryToHex(String bin) {
        return String.format("%21X", Long.parseLong(bin, 2));
    }
}