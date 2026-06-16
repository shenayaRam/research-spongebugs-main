package com.sorald;

public class C42637 {

    // Private constructor to avoid hiding the implicit public one
    private C42637() {}

    public static int m(int i, int j) {
        if (i > j)
            return 0;
        else
            i += 2;
        return i;
    }
}