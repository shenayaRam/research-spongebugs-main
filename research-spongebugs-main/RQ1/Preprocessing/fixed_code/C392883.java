package com.sorald;

public class C392883 {

        // No need to use this constructor as it is a default one
    }

    public static int getIndex(int[] arr) {
        long sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        int leftSum = 0;

        for (int i = 0; i < arr.length; i++) {
            if (leftSum == sum - (arr[i] + leftSum)) {
                return i;
            }
            leftSum += arr[i];

        }
        return -1;
    }
}