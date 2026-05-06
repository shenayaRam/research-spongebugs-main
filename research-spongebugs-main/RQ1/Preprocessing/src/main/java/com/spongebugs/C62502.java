package com.sorald;
public class C62502{
public static int max(int[] integers) {
    int max = integers[0];
    for (int i = 1; i < integers.length; i++)
        max = Math.max(max, integers[i]);
    return max;
}

}
