package com.sorald;

// <start issue>
public class C103213{
// <end issue>
public static boolean check(final int n) {
    int m = Math.abs(n);
    while (m > 0) {
        if (m % 7 == 7)
            return true;
        
        m /= 10;
    }

    return n % 7 == 0;
}
}