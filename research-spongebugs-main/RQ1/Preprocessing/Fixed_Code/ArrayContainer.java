package com.sorald;

public class ArrayContainer {
    private static final int SIZE_A = 1;
    private static final int SIZE_B = 2;
    private static final int SIZE_C = 3;
    private static final int SIZE_D = 4;
    private static String[] a;
    private static String[] b;
    private static String[] c;
    private static String[] d;
    private static String[][] all;

    private ArrayContainer() {
        a = new String[SIZE_A];
        b = new String[SIZE_B];
        c = new String[SIZE_C];
        d = new String[SIZE_D];
        all = new String[][] { a, b, c, d };
    }

    public String[] getA() {
        return a;
    }

    public String[] getB() {
        return b;
    }

    public String[] getC() {
        return c;
    }

    public String[] getD() {
        return d;
    }

    public String[][] getAll() {
        return all;
    }
}