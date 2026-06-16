package com.sorald;

private C194074() {}

public class C194074 {
    static int compareUnsigned(int x, int y) {
        if (x >= 0 && y < 0) {
            return -1;        // y is actually greater than x if unsigned
        }
        else if (x < 0 && y >= 0) {
            return 1;         // x is greater than y if unsigned
        } else {
            return Integer.compare(x, y);
        }
    }
}