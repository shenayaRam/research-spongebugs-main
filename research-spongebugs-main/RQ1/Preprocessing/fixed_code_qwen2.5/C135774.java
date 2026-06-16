package com.sorald;

import java.util.Arrays;

public class C135774 {

    // <end issue>
    public static boolean testAllTrue(boolean[] booleanArray) {
        for (boolean eval : booleanArray) {
            if (!eval) {
                return false;
            }
        }
        return true;
    }

}