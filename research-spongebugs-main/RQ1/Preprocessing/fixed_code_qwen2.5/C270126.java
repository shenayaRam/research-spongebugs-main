package com.sorald;

public class C270126 {
    // <end issue>
    private int sPrime;

    public C270126(int sPrime) {
        this.sPrime = sPrime;
    }

    public static boolean IsItPalin(int sPrime) {
        int copy = sPrime;
        int reverse = 0;

        while (sPrime > 0) {
            int p = sPrime % 10;
            reverse = reverse * 10 + p;
            sPrime = sPrime / 10;
        }

        return copy == reverse;
    }
}