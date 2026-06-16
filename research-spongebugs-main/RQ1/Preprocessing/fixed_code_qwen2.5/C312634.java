package com.sorald;

// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C312634 {
    private static int counter(int[] A) {
        int e = A.length;
        int count = 0;
        for (int i = 0; i < e; i++) {
            for (int j = 1; (j < e - 1) && (i != j); j++) {
                for (int k = 2; (k < e - 2) && (j != k); k++) {
                    if (A[i] + A[j] + A[k] == 0) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

}