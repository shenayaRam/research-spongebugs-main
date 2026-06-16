package com.sorald;
import java.util.Arrays;

public class C26137 {
    private int[] array;

    public C26137(Integer[] array) {
        this.array = Arrays.copyOf(array, array.length);
    }

    public static void printArrayAndIntegerCount(Integer[] array, String filename) {
        for(int i = 0; i < array.length; i++) {
            System.out.println("Element at index " + i + ": " + array[i]);
        }
    }
}