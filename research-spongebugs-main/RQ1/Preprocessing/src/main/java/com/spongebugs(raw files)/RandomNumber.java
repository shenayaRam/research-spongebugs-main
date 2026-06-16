package com.sorald;
import java.util.Random;

public class RandomNumber {
    private static Random random = new Random();
    private static final int maximumDigits = 1023;
    private static final int minimumDigits = 16;

    public static void main(String[] args) {
        Integer randInt = random.nextInt((maximumDigits - minimumDigits) + 1) + minimumDigits;
        System.out.println("random binary is: " + Integer.toBinaryString(randInt));
    }
}

