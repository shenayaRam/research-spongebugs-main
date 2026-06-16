package com.sorald;

public class C118181 {
    // <end issue>

    private C118181() {   // no need for this as it's private
        throw new AssertionError("No private constructor is allowed.");
    }

    public static int[] collapse(int[] a) {
        int[] b = new int[a.length / 2];
        int outputIndex = 0;
        for (int j = 1 ; j < a.length ; j+=2) {    //goes thru original array
            b[outputIndex++] = a[j - 1] + a[j];
        }
        return b;
    }
}