package com.sorald;

/**
 * A class to demonstrate private constructor behavior.
 */
private class C78608 {
    private C78608() {
        // Private constructor prevents instantiation without explicitly calling it
        throw new RuntimeException("This is a private constructor and should not be called.");
    }

    // Public method to demonstrate functionality
    public static void a(int b) {
        if (b < 0) {
            return;
        }
        System.out.println(b);
        a(b - 1);
        System.out.println(b + " is done");
    }
}