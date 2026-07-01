package com.sorald;

public class C101693 {

    private C101693() {
        // Utility class
    }

    public static int[] array() {
        int[] arr = {0, 1};
        changeArr(arr);
        return arr;
    }

    public static void changeArr(int[] arr) {
        arr[0] = 100;
        arr[1] = 101;
    }

    public static int m() {
        int value = 0;
        changeM(value);
        return value;
    }

    public static void changeM(int m) {
        // Intentionally left blank
    }
}