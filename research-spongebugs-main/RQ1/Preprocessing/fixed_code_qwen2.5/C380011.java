package com.sorald;
public class C380011 {
    private C380011() {
        // Private constructor to prevent instantiation from outside.
    }

    public static String toString(int[] a) {
        if (a == null)
            return "null";
        int iMax = a.length - 1;
        if (iMax == -1)
            return "[]";

        StringBuilder b = new StringBuilder();
        b.append('[');
        for (int i = 0; i < iMax + 1; i++) {
            b.append(a[i]);
            if (i != iMax)
                b.append(", ");
        }
        b.append(']');
        return b.toString();
    }
}