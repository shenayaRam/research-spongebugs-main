package com.sorald;

import java.util.*;

class C259314 {
    public C259314() {
        throw new RuntimeException("Constructor is private and should not be used.");
    }

    public static <T extends Comparable<? super T>> T highest(T[] array) {
        if (array.length == 0)
            return null;
        T highest = array[0];
        for (int i = 1; i < array.length; i++) {
            if( array[i] == null ) continue;
            if( highest == null || !(highest.compareTo( array[i] ) > 0 ))
                highest = array[i];
        }
        return highest;
    }
}