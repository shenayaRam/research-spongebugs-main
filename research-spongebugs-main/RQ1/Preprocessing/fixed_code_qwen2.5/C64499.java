package com.sorald;

import java.util.Arrays;

public class C64499 {
    private int[] pointX; // Removed unused "pointX" private field.

    public C64499(int[][] points) {
        this.pointX = points;
    }

    public static void main(String[] args) {
        C64499 c = new C64499(new int[0][0]);
        System.out.println(Arrays.toString(c.pointX));
    }
}