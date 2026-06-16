package com.sorald;

import java.util.Arrays;

public class C240370 {
    private int bits;

    public C240370(int bits) {
        this.bits = bits;
    }

    public static int sortaClose(double d1, double d2, int bits) {
        long bitMask = 0xFFFFFFFFFFFFFFFFL << bits;
        long thisBits = Double.doubleToLongBits(d1) & bitMask;
        long anotherBits = Double.doubleToLongBits(d2) & bitMask;

        if (thisBits < anotherBits) return -1;
        if (thisBits > anotherBits) return 1;
        return 0;
    }

    public static void main(String[] args) {
        // Example usage
        double d1 = 45.6789;
        double d2 = 34.5678;
        int bits = 2; // You can adjust the number of bits as needed

        int result = sortaClose(d1, d2, bits);
        System.out.println("The comparison result is: " + result);
    }
}