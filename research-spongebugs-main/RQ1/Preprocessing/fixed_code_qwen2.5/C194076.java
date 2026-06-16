package com.sorald;

import java.util.*;

class C194076 {
    private C194076() { }

    static int compareUnsigned(int x, int y) {
        return Integer.compare(x + Integer.MIN_VALUE, y + Integer.MIN_VALUE);
    }
}