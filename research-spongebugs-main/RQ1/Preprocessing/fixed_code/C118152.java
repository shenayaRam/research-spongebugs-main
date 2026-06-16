package com.sorald;

public class C118152 {
// <end issue>
public static int minGap(int[] a) {
    int gap = 0;
    int min = Integer.MAX_VALUE;
    for (int i = 0 ; i < (a.length - 1) ; i++) {
        gap = Math.abs(a[i + 1] - a[i]);
        if (i==0 || gap < min) min = gap;
        System.out.println(gap);
    }
    return min;
}