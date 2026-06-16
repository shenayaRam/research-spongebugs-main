package com.sorald;

public class C168682 {
    // <end issue>

    public static boolean equals(Long a, Long b) {
        if (a == null && b == null) return true;
        else if ((a == null) != (b == null)) return false;
        else return a.equals(b);
    }
}