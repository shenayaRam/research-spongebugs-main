package com.sorald;

import java.util.Arrays;

public class C259309 {
    private C259309() {
        // Private constructor is not allowed.
    }

    public static <T extends Comparable<T>> T Max(T[] arr) {
        T current = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i].compareTo(current) > 0) {
                current = arr[i];
            }
        }
        return current;
    }

    public static void main(String[] args) {
        // Example usage
        int[] numbers = {5, 3, 8, 1};
        T result = Max(numbers);
        System.out.println("The maximum value is: " + result);
    }
}