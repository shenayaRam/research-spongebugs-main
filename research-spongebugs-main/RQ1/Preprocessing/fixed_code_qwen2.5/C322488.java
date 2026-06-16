package com.sorald;
public class C322488 {
    private final int numbers;


    public static String isPrime(int numbers) {
        if (numbers == 1 || numbers == 0) {
            return "Not Prime";
        }

        for (int i = 2; i < numbers; i++) {
            if (numbers % i == 0) {
                return "Not Prime";
            }
        }

        return "Prime";
    }
}