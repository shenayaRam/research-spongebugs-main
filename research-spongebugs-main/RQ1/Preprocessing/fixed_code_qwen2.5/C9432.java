package com.sorald;

public class C9432 {
    private C9432() {
        // Private constructor is not recommended for use in public APIs.
    }

    static void reverseArray(int[] arr) {
        for (int start = 0, end = arr.length - 1; start <= end; start++, end--) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
        }
    }
}