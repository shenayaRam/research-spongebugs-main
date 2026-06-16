package com.sorald;

public class C235032 {
    public static void main(String[] args) {
        int calculated_value = dow(2014, 7, 31);
        // <end issue>
    }

    public static int dow(int y, int m, int d) {
        int[] t = {0, 3, 2, 5, 0, 3, 5, 1, 4, 6, 2, 4};
        y -= (m < 3 ? 1 : 0);
        return (y + y/4 - y/100 + y/400 + t[m-1] + d) % 7;
    }
}