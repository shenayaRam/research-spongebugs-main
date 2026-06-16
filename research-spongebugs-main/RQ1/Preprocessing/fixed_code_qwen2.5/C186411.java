package com.sorald;

public class C186411 {
    // <end issue>
    // Iterative Solution
    public static String bar(final int n) {
        final StringBuilder builder = new StringBuilder();
        for (int i = 1; i <= n ; i++) {
            for (int j = 1; j <= i ; j++) {
                builder.append(j);
            }
            builder.append(" ");
        }
        return builder.toString();
    }
}