package com.sorald;

public class C229306 {
    private C229306() {}

    public static int power(int base, int exponent) {
        if (exponent == 0) {
            System.out.println(1); // for display
            return 1;
        }
        else {
            int rem = power(base, exponent - 1);
            if (rem > 1) {
                System.out.println(rem); // for display
            }
            return base * rem;
        }
    }
}