package com.sorald;

public class C102317 {

    private C102317() {
        // Prevent instantiation
    }

    /* returns gcd of two numbers: a and b */
    public static int gCd(int a, int b) {
        if (b == 0) {
            return a;
        }
        return gCd(b, a % b);
    }

    /* returns gcf of an array of numbers */
    public static int gCd(int[] numbers) {
        int result = numbers[0]; // first number

        for (int i = 1; i < numbers.length; i++) {
            result = gCd(result, numbers[i]); // gcf of itself and next #
        }
        return result;
    }
}