package com.sorald;

public class C31 {

    public static <T> boolean oneValue(java.util.List<T> in) {
        if (in == null) {
            return false;
        }
        // Convert list to a set and check if it has only one element.
        return new java.util.HashSet<>(in).size() == 1;
    }
}