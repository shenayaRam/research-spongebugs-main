package com.sorald;

public class C294073 {
    // <end issue>
    private C294073() {}

    public static int newStyleSum(final int... numbers) {
        int sum = 0;
        for (final int number : numbers) {
            sum += number;
        }
        return sum;
    }

}