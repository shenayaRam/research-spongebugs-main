package com.sorald;

class C20874 {
    private C20874() {
        // Private constructor to prevent instantiation
    }

    public static int recursionTest(int num) {
        if (num < 10) {
            return recursionTest(num + 1);
        }

        return num;
    }
}