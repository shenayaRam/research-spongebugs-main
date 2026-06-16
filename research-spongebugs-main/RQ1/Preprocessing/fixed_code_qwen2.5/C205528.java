package com.sorald;

public class C205528 {
    private static final int[] FOREGROUND_BLUE = {1, 2, 5, 7, 12, 14, 16, 18};
    private static final int[] FOREGROUND_GREEN = {3, 4, 6, 8, 9, 10, 11, 13, 15, 17};

    public C205528() {
        // Private constructor to hide the implicit public one.
        this.foregroundBlue = FOREGROUND_BLUE;
        this.foregroundGreen = FOREGROUND_GREEN;
    }

    public static void main(String[] args) {
        // Main method to test the class
        System.out.println("Foreground Blue: " + Arrays.toString(FOREGROUND_BLUE));
        System.out.println("Foreground Green: " + Arrays.toString(FOREGROUND_GREEN));
    }
}