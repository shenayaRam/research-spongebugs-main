package com.sorald;
import java.util.Arrays;

class C209727 {
    private int[] a = {1, 2, 3, 4};
    
    public static String toString(Object o) {
        // <start issue>
        return Arrays.toString(o);
        // <end issue>
    }
}