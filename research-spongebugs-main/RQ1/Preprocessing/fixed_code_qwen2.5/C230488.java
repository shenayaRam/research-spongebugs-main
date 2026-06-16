package com.sorald;

public class C230488 {
    private int a, b, c; // <start issue>

    public static int max3(int a, int b, int c) {
       int max = a;
       if (b > max) max = b;
       if (c > max) max = c;
       System.out.println(max);
       return max;
    }
}