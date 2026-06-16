package com.sorald;
// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C330487 {
    private static double calctotal(int Q1, int D1, int N1, int P1) {
        return ((0.25 * Q1) + (0.1 * D1) + (0.05 * N1) + (0.01 * P1));
    }
}