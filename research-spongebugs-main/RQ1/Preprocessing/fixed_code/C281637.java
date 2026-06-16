package com.sorald;

public class C281637 {
    // <end issue>

    private static int closestNumber(int num) {
        for (int i = num + 1; i < Integer.MAX_VALUE; i++) {
            if ((i+"").matches("^[47]+$")) {
                return i;
            }
        }
        throw new RuntimeException("Your number was too close to Integer's max value!");
    }

}