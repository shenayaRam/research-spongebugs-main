package com.sorald;

public class C206844 {
    // <end issue>

    // Private constructor for hiding the implicit public one.
    private C206844() {}

    public static int intArrayToInt(int[] arr) {
        StringBuilder ret = new StringBuilder();
        for (int i = 0; i < arr.length; i++) {
            ret.append(arr[i]);
        }
        return Integer.parseInt(ret.toString());
    }
}