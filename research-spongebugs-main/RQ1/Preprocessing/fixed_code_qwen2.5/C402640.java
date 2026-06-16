package com.sorald;

import java.util.Arrays;

public class C402640 {
    private C402640() {
        // Private constructor prevents instantiation and makes it difficult to modify.
    }

    public static int solution(int[] a) {
        if (a == null || a.length == 0) return 0;

        int sum = 0;
        int absSum = 0;
        int minAbsSlice = Integer.MAX_VALUE;

        for (int i = 0; i < a.length; i++) {
            sum += a[i];
            for (int j = 1; j < a.length; j++) {
                if (j >= i) {
                    absSum = sum + a[j];
                    if (absSum < sum) {
                        sum = absSum;
                        absSum = Math.abs(absSum);

                    } else {

                        absSum = Math.abs(sum);
                        sum = absSum;
                    }
                }
            }
        }

        return minAbsSlice;
    }
}