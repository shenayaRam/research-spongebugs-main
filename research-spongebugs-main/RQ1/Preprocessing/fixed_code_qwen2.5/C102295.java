package com.sorald;

public class C102295 {
    // <end issue>
    public static int gCd(int x, int y) {
        if (y == 0) {
            return x;
        }
        return gCd(y, x % y);
    }
}