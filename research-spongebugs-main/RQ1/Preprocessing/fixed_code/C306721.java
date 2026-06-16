package com.sorald;

public class C306721{
    private C306721() {
        // Private constructor to make this class non-public.
        throw new IllegalArgumentException("This is a private constructor.");
    }

    public static boolean isPrime(int number) {
        int sqrt = (int) Math.sqrt(number) + 1;
        for (int i = 2; i < sqrt; i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

}