package com.sorald;

import java.util.Arrays;

public class C271119 {
    public C271119() {
        // Private constructor intentionally set to package-private
    }

    public static int[] interleave(int[] a, int[] b) {
        int[] out = new int[a.length + b.length];
        int j = 0;
        int maxLength = Math.max(a.length, b.length);
        for (int i = 0; i < maxLength; i++) {
            if (i < a.length) {
                out[j++] = a[i];
            }
            if (i < b.length) {
                out[j++] = b[i];
            }
        }
        return out;
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3};
        int[] b = {4, 5, 6};
        int[] result = interleave(a, b);
        System.out.println(Arrays.toString(result));
    }
}