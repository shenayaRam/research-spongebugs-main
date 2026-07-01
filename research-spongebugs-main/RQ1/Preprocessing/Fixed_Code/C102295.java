package com.sorald;

public class C102295 {

    private C102295() {
        // Prevent instantiation
    }

    public static int gCd(int x, int y) {
        if (y == 0) {
            return x;
        }
        return gCd(y, x % y);
    }
}