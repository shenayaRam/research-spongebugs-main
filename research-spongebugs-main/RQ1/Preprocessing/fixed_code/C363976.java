package com.sorald;

// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C363976 {
    private C363976() {
    }

    public static void swap(boolean[] a, int index1, int index2) {
        boolean tmp = a[index1];
        a[index1] = a[index2];
        a[index2] = tmp;
    }
}