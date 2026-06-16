package com.sorald;

public class C61398{

    private C61398() {
        throw new IllegalArgumentException("Cannot instantiate an instance of " + getClass().getName());
    }

    public static double[] scaleA(double[] a, double s) {
        double[] b = new double[a.length];
        for(int i = 0; i < a.length; i++)
            b[i] = a[i]*s;
        return b;
    }
}