package com.sorald;

public class C63713 {
    private int[] arr; // Change this to a private instance field

    public C63713(int[] arr) {
        this.arr = arr;
    }

    public static int maximum(int[] arr) {
        if (arr == null || arr.length == 0) throw new IllegalArgumentException("Array cannot be null or empty");
        int max = Integer.MIN_VALUE;

        for (int i : arr) {
            if (i > max) {
                max = i;
            }
        }

        return max;
    }
}