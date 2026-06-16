package com.sorald;

public class C296580{
    // <end issue>

    private static boolean contains(Integer[] a, Integer v) {
        for (Integer t : a) {
            if (t.equals(v)) {
                return true;
            }
        }
        return false;
    }
}