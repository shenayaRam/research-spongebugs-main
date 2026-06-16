package com.sorald;

public class C17444 {
    private static boolean isFirstElementNull(String[] array) {
        boolean isFirstElementNull = array[0] == null;
        for (int i = 1; i < array.length; i++) {
            if (isFirstElementNull) {
                return false;
            } else {
                if (!array[0].equals(array[i])) {
                    return false;
                }
            }
        }

        return true;
    }
}