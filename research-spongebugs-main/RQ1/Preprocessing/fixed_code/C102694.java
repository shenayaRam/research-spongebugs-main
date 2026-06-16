package com.sorald;

public class C102694 {
    // <end issue>

    // only test up until the square root of that number
    public static boolean isPrime(long n) {
        if (n < 2) {
            return false;
        } else if (n == 2) {
            return true;
        }

        // only test up until the square root of that number
        for (int i = 2; i < Math.pow(n, 0.5) + 1; i++) {
            if (n % i == 0) {
                return false; // found a factor, it's not prime
            }
        }
        return true; // hasn't found a factor and returned false, so it's prime
    }

}