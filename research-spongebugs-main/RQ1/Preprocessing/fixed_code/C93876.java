package com.sorald;

public class C93876 {
    // Private constructor for hiding the implicit public one.
    private C93876() {}

    public static void printArray(int[] array) {
        System.out.println("Printing array: ");
        for (int i = 0; i < array.length; i++) {
            System.out.printf("%7d", array[i]);
            if ((i + 1) % 10 == 0) {
                System.out.println();
            }
        }
        System.out.println();
    }
}