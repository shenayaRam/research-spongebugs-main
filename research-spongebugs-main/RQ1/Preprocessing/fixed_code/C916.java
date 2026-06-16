package com.sorald;

public class C916 {
    // Add a private constructor to hide the implicit public one.
    private C916() {
        throw new IllegalStateException("The constructor should not be called.");
    }

    // Remove this unused "G_W" private field.
    private static final int G_W = 30;

    // Remove this unused "G_H" private field.
    private static final int G_H = 30;
}