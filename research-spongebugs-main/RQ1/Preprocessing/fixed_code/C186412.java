package com.sorald;

import java.util.*;

class C186412 {
    private C186412() {}

    public static String foo(final int n) {
        if (n == 1) {
            return 1 + " ";
        }

        StringBuilder s = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            s.append(i);
        }
        return foo(n - 1) + s.toString() + " ";
    }
}