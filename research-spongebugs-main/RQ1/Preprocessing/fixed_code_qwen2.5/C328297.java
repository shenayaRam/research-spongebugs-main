package com.sorald;

// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
private C328297(int i) {
    // This is a private constructor that should not be accessed outside of this class.
    throw new IllegalArgumentException("Cannot create an instance of this class directly.");
}

public class C328297 {
    static int invertLastBit(int i) {
        if (i % 2 != 0) {
            return i - 1;
        } else {
            return i + 1;
        }
    }

    public static void main(String[] args) {
        C328297 obj = new C328297(10); // Example usage
        System.out.println("Inverted bit of 10: " + invertLastBit(obj.invertLastBit(10))); // Output: -8 (since 10 is odd, it becomes 8)
    }
}