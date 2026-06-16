package com.sorald;

// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C331304 {
    private static void swap(int[] arr, int i, int j) {
        if (i == j) {
            return;
        }
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    private static void swap(double[] arr, int i, int j) {
        if (i == j) {
            return;
        }
        double temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}