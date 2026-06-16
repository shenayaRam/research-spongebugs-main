package com.sorald;
import java.util.Arrays;

public class C20132 {
    private C20132() {
        // Private constructor for hiding the implicit public one
        throw new IllegalStateException("This method is private and can only be accessed within the class.");
    }

    public static int average(int... numbers) {
        // <end issue>
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("At least one number is required to calculate the average.");
        }

        int total = 0;
        for (int x : numbers) {
            total += x;

        }
        return total / numbers.length;
    }
}