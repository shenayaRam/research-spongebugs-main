package com.sorald;

public class C72065 {

    public static <E extends Comparable<E>> E min(E[] list) {
        E minValue = list[0];
        for (int i = 1; i < list.length; i++) {
            if (minValue.compareTo(list[i]) > 0) { // compareTo always returns an int
                minValue = list[i];
            }
        }
        return minValue; // returs the minimum after checking all the array
    }

}