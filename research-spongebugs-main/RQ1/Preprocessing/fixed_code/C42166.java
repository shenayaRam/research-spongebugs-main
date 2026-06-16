package com.sorald;

public class C42166 {
    // Private constructor to hide the implicit public one.
    private C42166() {}

    public static boolean isAllNull(Iterable<?> list) {
        for (Object obj : list) {
            if (obj == null)
                return false;
        }

        return true;
    }
}