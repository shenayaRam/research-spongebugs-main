package com.sorald;

public class C20876 {
    private C20876() {
        // Implementation not needed for this problem
    }

    public static int recursionTest(int num) {
        while (num < 10) {
            recursionTest(++num);
            if (num < 10) {
                break;
            }
        }
        return num;
    }
}