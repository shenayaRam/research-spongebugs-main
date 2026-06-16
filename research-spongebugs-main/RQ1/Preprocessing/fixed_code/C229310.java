package com.sorald;

class C229310 {
    private C229310() {
        // Private constructor
    }

    public static int power(int base, int exponent) {
        if(exponent == 0)
            return 1;
        else
            return base * power(base, exponent-1);
    }
}