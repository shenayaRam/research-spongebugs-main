package com.sorald;

import java.util.function.BiFunction;

public class C330819 {
    public static double slope(int x1, int y1, int x2, int y2) {
        // Cast one of the operands of this subtraction operation to a "double". (BUG, minor)
        return ((double) y2 - y1) / ((double) x2 - x1);
    }

    public static void main(String[] args) {
        System.out.println("slope is : " + slope(5, 11, 1, 3));
    }
}


This fix addresses the issues by casting one of the operands to a `double`, ensuring type safety and readability.