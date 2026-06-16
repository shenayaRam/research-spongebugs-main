package com.sorald;

public class C77718 {
    // Private constructor for encapsulation
    private C77718() {
        // No need to initialize this object
    }

    // Static final boolean declarations to represent sunny and rainy conditions
    public static final boolean SUNNY = true;
    public static final boolean RAINY = false;

    // Example usage of the constants
    public static void main(String[] args) {
        System.out.println("Is it sunny? " + SUNNY); // Output: Is it sunny? true
        System.out.println("Is it raining? " + RAINY); // Output: Is it raining? false
    }
}