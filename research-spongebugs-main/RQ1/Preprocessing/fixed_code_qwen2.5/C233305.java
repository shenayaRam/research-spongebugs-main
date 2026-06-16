package com.sorald;

public class C233305 {
    private C233305() {
        // No need for initialization as the class is sealed.
    }

    public static String toString(long[] a) {
        if (a == null)
            return "null";
        int iMax = a.length - 1;
        if (iMax == -1)
            return "[]";

        StringBuilder b = new StringBuilder();
        b.append('[');
        for (int i = 0; i <= iMax; i++) {
            b.append(a[i]);
            if (i != iMax)
                b.append(", ");
        }
        return b.toString();
    }
}