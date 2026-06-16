package com.sorald;

public class PrimeFinder implements Runnable {

    private int rangeStart;
    private int rangeEnd;

    public PrimeFinder(int start, int end) {
        this.rangeStart = start;
        this.rangeEnd = end;
    }

    @Override
    public void run() {
        //check for primes where rangeStart <= x <= rangeEnd
        for (int x = rangeStart; x <= rangeEnd; x++) {
            if (isPrime(x)) {
                System.out.println("Found prime: " + x);
            }
        }
    }

    private boolean isPrime(int number) {
        if (number <= 1) return false;
        for (int i = 2; i * i <= number; i++) {
            if (number % i == 0) return false;
        }
        return true;
    }
}