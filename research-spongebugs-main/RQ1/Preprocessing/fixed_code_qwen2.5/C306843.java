package com.sorald;
public class C306843 {
    public static int mat(final int[] a) {
        int[] a2 = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            a2[i] = a[i] + 10;
        }
        System.out.println("Mat Function");
        for (int i = 0; i < a2.length; i++) {
            System.out.println(a2[i]);
        }
        return 1;
    }
}