package com.sorald;

import java.util.*;

public class C163314 {
    private C163314() {}

    // n should be positive
    public static String convertBinary(int n) {
        if (n == 0) {
            return "0";
        }

        StringBuilder sb = new StringBuilder();
        while (n > 0) {
            sb.append((n & 1));
            n >>= 1;
        }
        return sb.reverse().toString();
    }
}