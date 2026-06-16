package com.sorald;

public class C313797 {
    // Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
    private static boolean isEven(int a) {
        boolean isEven = false;
        if (a % 2 == 0) {
            System.out.println("The output is true."); // Displays
            isEven = true; // Does not display
        }

        return isEven;
    }
}