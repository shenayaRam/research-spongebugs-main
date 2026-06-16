package com.sorald;
public class C43589 {

    private int number;

    public C43589(int number) {
        this.number = number;
    }

    public static int reverse(int number) {
        int reverse = 0;
        int remainder = 0;
        do {
            remainder = number % 10;
            reverse = reverse * 10 + remainder;
            number = number / 10;

        } while (number > 0);

        return reverse;
    }
}