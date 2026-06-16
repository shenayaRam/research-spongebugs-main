package com.sorald;
public class C46906 {
    public static void main(String[] args) {
        long elements = 2L * Integer.MAX_VALUE + 150000;
        // Bug in the cast operation.
    }
}