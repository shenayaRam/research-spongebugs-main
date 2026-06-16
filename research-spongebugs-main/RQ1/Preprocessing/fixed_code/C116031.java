package com.sorald;

public class C116031 {
    // <end issue>

    private C116031() {
        // Hide the implicit public constructor
        // This is a convention for hiding the default constructor in subclasses.
    }

    public static long countwhat(int length) {
        long count = 0;
        for (int i = 0; i < length; i++) {
            for (int j = i; j < length; j++) {
                for (int k = i + 1; k <= j; k++) {
                    count++;
                }
            }
        }
        return count;
    }
}