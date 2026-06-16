package com.sorald;

public class C353879 {

    public static boolean isPrime(int number) {
        if (number != 2) {
            for (int i = 2; i < number; i++) {
                if (number % i == 0) {
                    System.out.println(number + " is composite");
                    return false;
                }
            }
        }
        System.out.println(number + " is prime");
        return true;
    }

    // Fix the line below: The current implementation checks for divisibility by all numbers from 2 to n-1, which is unnecessary since we only need to check up to the square root of the number.
}