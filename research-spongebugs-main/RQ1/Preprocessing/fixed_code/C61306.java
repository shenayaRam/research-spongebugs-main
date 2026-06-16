package com.sorald;
private C61306() {
    // Implement a private constructor to make the class non-public
    throw new UnsupportedOperationException("This class is not intended to be instantiated directly.");
}

public class C61306 {
    public static int abs(int i) {
        return Math.max(i, ~i);
    }

}