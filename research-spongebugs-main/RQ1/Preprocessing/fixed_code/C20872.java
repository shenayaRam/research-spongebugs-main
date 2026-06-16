package com.sorald;

class C20872 {
    private C20872() {
        // Private constructor implementation
    }

    public static int recursionTest(int num) {
        if (num < 10) {
            return recursionTest(++num);
        }
        return num;
    }
}