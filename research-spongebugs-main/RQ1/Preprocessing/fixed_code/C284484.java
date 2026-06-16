package com.sorald;

public class C284484 {
    // <end issue>

    public static int Han(int m, char a, char b, char c) {
        int count = 0;
        if (m > 0) {
            count += Han(m - 1, a, c, b);
            System.out.println("Move disc from " + a + " to " + b);
            count++;
            count += Han(m - 1, b, a, c);
        }
        return count;
    }

}