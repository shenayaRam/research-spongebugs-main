package com.sorald;

import java.util.*;

public class C126227 {
    private C126227() {}

    public static int fact(int n, int depth) {
        if (n <= 1) {
            return 1;
        }
        return n * fact(n - 1, depth + 1);
    }
}