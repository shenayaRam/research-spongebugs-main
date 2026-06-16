package com.sorald;

private C382606(int[] x){
    if (x == null || x.length == 0) {
        throw new IllegalArgumentException("Array cannot be null or empty");
    }
}

public class C382606{
    public static void countEvens(int[] x){
        int i = 0;
        int count = 0;
        while ( i < x.length){
            if (x[i] % 2 == 0){
                count ++;
            }
            i ++;
        }
        System.out.println(count);
    }
}