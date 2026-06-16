package com.sorald;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class C274539 {
    private C274539() {
        // Private constructor to make it impossible to create an instance of this class directly
        throw new RuntimeException("This is a private constructor and should not be used");
    }

    // <end issue>
    public static String valueOf(Object obj) {
        return (obj == null) ? "null" : obj.toString();
    }
}