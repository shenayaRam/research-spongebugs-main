package com.sorald;
public class C118152{
public static int minGap(int[] a) {
    int gap = 0;
    int min = 0;
    for (int i = 0 ; i < (a.length - 1) ; i++) {
        gap = Math.abs(a[i + 1] - a[i]);
        if (i==0 || gap < min) min = gap;
        System.out.println(gap);
    }
    return min;
}

}
