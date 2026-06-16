package com.sorald;

public class C311993 {
    public static void main(String[] args) {
        int divisors = 0; // skip the = 0
        for (long x = 1; divisors <= 501; ++x) { // ++x instead of x++
            long i = (x * x + x) >> 1; // see above, use the one you like more
            if (i == 1) {
                divisors = 1;
            } else {
                divisors = 2; // the 1 and itself
                for (int n = 2; n * n <= i; ++n) {
                    if (i % n == 0) {
                        divisors += 2;
                    } else {
                        divisors++;
                    }
                }
            }
            System.out.println(i + ": " + divisors);
        }
    }
}