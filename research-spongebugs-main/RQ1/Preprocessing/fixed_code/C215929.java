package com.sorald;

public class C215929 {
    // <end issue>
    final static int[] signsInc = new int[]{-1, 1};
    public static int makeSmaller(final int num) {
        return (num != 0) ? (num + signsInc[(num>>>31)]) : 0;
    }
}