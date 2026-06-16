package com.sorald;

import java.util.*;

class C227910 {
    private int intValue; // <start issue>
    public void setValue(int intValue) { // <end issue>
        this.intValue = intValue;
    }

    public static String valueOf(int i) {
        return Integer.toString(i);
    }
}