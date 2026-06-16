package com.sorald;

class C232921 {
    private C232921() {
        // Constructor implementation if needed
    }

    public static boolean isPrime(int n) {
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}