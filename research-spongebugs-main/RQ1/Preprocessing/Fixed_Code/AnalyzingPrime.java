package com.sorald;

public class AnalyzingPrime {

    public static boolean isPrime(int n) {
        if (n == 1) {
            return false;
        }
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int counter = 0;
        int number = 10000;
        int primeCount = 4;
        for (int i = 2; i <= number; i++) {
            if (isPrime(i)) {
                counter++;
            }
        }
        System.out.println("There are " + counter + " prime numbers.");
        System.out.println("And if you care, the " + primeCount + "th prime number is " + nthPrime(primeCount) + ".");
    }

    public static int nthPrime(int n) {
        int i = 1;
        int nthcounter = 0;
        while (nthcounter < n) {
            i++;
            if (isPrime(i)) {
                nthcounter++;
            }
        }
        return i;
    }
}