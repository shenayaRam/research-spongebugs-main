package com.sorald;

public class C131363 {
    // <end issue>
    private static int[] sqeeze2(int[] a) {
        if (a.length == 0) {
            return a;
        }
        for (int i = 0; i < a.length; i++) {
            if (a[i] != 0 && index < a.length) {
                a[index] = a[i];
                a[i] = 0;
                index++;
            }
        }
        return a;
    }
}