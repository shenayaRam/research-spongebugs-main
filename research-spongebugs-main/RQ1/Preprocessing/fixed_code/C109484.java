package com.sorald;

public class C109484 {
    // <end issue>

    private static int sumDivByX(int n, int x) {
        if (n < x || x < 1) {
            return 0;
        }
        int d = n / x;
        return (x * d) + sumDivByX(n - x , x);
    }

}