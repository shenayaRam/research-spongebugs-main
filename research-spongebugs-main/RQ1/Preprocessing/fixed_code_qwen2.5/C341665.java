package com.sorald;

import java.math.BigDecimal;
import java.util.Arrays;

public class C341665 {
    public float findAvg(int a[], int n) {
        if (n == 1) {
            return a[0];
        } else {
            // Calculate sum of n-1 numbers = (n-1) * (avg of n-1 numbers)
            // and add nth number to it ( i.e. a[n-1])
            double sum = a[n - 1] + (double) n;
            BigDecimal avg = new BigDecimal(sum);
        }
        return avg.doubleValue();
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3};
        float result = C341665.findAvg(a, 3);
        System.out.println("The average of the array is: " + result);
    }
}