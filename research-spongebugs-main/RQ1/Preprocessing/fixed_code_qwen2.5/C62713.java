package com.sorald;
public class C62713 {
    private int[] array;  // Changed name from "array" to "array" for privacy

    public C62713(int[] array) {
        this.array = array;
    }

    public static double calculateAverage(int[] array) {
        if (array == null || array.length < 2) {
            throw new IllegalArgumentException("Array must contain at least two elements.");
        }
        
        double sum = 0.0;
        for (int i = 0; i < array.length; i++) {
            sum += array[i];
        }
        
        return sum / array.length;
    }
}