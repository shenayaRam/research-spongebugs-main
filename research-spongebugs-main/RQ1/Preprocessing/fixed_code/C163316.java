package com.sorald;

public class C163316 {
// <end issue>

    public static String convertBinary(int n) {
        StringBuilder sb = new StringBuilder();
        while (n > 0) {
            sb.append((n % 2));
            n /= 2;
        }

        return sb.reverse().toString();
    }
}