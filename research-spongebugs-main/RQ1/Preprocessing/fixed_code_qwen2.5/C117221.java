package com.sorald;

public class C117221 {
    private int x; // Hide the implicit public one

    public C117221() { // Constructor to initialize x with 2
        x = 2;
    }

    public static void f(int x, int[] y, int[] z) {
        y[0] = x; // Reference to the newly created int array is not being used here
        z = new int[5]; // Reassign z with a new reference to the newly created int array
    }
}