package com.sorald;

public class C198688 {
    public C198688() {
        throw new IllegalArgumentException("This method is not allowed.");
    }
    
    public static int findMaxSumOfArray(int[] A) {
        int[] T = new int[A.length];
        int sum = 0;

        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        int max3 = Integer.MIN_VALUE;
        int max1index = 0;
        int max2intex = 0;

        for (int i = 0; i < A.length; i++) {
            if (A[i] < 0) {
                T[i] = sum;
                sum = 0;
            } else if (i == A.length - 1) {
                sum += A[i];
                T[i] = sum;
                sum = 0;
            } else {
                sum += A[i];
            }
        }

        for (int i = 0; i < T.length; i++) {
            if (max3 < T[i]) {
                if (max2 < T[i]) {
                    if (max1 < T[i]) {
                        max2index = max1index;
                        max3 = max2;
                        max2 = max1;
                        max1 = T[i];
                        max1index = i;
                    } else {
                        max3 = T[i];
                    }
                } else {
                    max3 = T[i];
                }
            }
        }

        return max1 + max2 + (Math.abs(max1index - max2intex) == 1 ? max3 : 0);
    }
}