package com.sorald;

// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C61357 {
    private C61357() { }

    static int abs(int n) {
        return (n ^ (n >> 31)) + (n >>> 31);
    }
}