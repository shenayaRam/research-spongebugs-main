package com.sorald;

public class C293070 {
    private C293070() {}

    public static void sort(int[] a) {
        int iMin;
        int n = a.length;
        for (int j = 0; j < n - 1; j++) {
            iMin = j;
            for (int i = j + 1; i < n; i++) {
                if (a[i] < a[iMin]) {
                    iMin = i;
                }
            }
            if (iMin != j) {
                swap(j, iMin, a);
            }
        }
    }

    public static void swap(int i, int j, int[] arr) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}