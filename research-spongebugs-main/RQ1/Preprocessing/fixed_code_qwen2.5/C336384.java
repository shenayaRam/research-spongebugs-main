package com.sorald;
// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C336384 {
    private C336384() {} // Hidden implicit public constructor

    static int hcf(int x, int y) {
        return (y == 0) ? x : hcf(y, x % y);
    }
}