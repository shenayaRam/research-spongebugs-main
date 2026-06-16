package com.sorald;

// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C61396 {
    // Hide the implicit public constructor
    private C61396() {}

    public static void scaleA(double[] a, double s) {
        for(int i = 0; i < a.length; i++)
            a[i] *= s;
    }
}