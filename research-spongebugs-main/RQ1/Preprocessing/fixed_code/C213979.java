package com.sorald;

import java.util.function.BiPredicate;

class C213979 {
    private int status = -1;

    // <start issue>
    public C213979(int a) {
        if (a == 10) {
            throw new IllegalArgumentException("Status must be 10");
        }
        this.status = a;
    }

    // <end issue>
    public static boolean checkStatus(int a) {
        return status == 10;
    }
}