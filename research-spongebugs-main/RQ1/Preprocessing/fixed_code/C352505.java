package com.sorald;
public class C352505 {

    private static int[] reArrangeNonZeroElement(int arr[]) {
        int count = 0;
        if (arr.length == 0)
            return arr;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[count++] = arr[i];
            }
        }

        while (count < arr.length) {
            arr[count++] = 0;
        }
        return arr;
    }
}