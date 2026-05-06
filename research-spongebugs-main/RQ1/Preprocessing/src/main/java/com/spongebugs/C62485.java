package com.sorald;
public class C62485{
public static int max(int[] integers) {
    int max = Integer.MIN_VALUE;
    for (int e : integers) max = Math.max(max, e);
    return max;
}

}
