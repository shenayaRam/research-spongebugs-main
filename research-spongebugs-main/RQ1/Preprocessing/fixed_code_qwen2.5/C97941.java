package com.sorald;
// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C97941<T> {
    static <T> T ternary(boolean cond, T a, T b) {
        if (cond) return a;
        else return b;
    }
}