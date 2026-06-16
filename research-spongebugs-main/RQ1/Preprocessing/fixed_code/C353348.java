package com.sorald;

public class C353348 {

    public static int max(int... values) {
        if (values == null || values.length < 1) { // <-- check for null.
            return -1;
        }
        int max = values[0];
        for (int i = 1; i < values.length; i++) { // <-- I'd start at 1 (not 0)
            if (values[i] > max) { // <-- braces
                max = values[i];
            }
        }
        return max;
    }

}