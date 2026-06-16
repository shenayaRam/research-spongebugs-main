package com.sorald;
import java.util.Arrays;

public class C2830 {
    private C2830() {
        // Constructor implementation
    }

    public static int indexOf(char[] array, char key) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == key)
                return i;
        }
        return -1;
    }
}


This corrected code includes a private constructor to hide the implicit public one, which is a common convention in Java when a class has multiple constructors.