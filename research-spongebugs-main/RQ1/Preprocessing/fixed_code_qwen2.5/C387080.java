package com.sorald;

import java.util.Arrays;

public class C387080 {
    private static int maxLength(int[] array) {
        if (array.length <= 1) return array.length; // check for null also

        int maxLength = 1;
        int curLength = 1;
        for (int i = 1; i < array.length; i++) {
            if ((array.length - i + curLength) <= maxLength) {
                return maxLength;
            }
            if (array[i] > array[i-1]) // use >= if equal elements count too
                curLength++;
            else {
                if (maxLength < curLength)
                    maxLength = curLength;
                curLength = 1;
            }

        }
        //final check (in case the last element is included in maxLength)
        if (maxLength < curLength)
            return curLength;
        return maxLength;
    }

    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5};
        System.out.println(maxLength(array));
    }
}