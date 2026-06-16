package com.sorald;
import java.util.Arrays;

public class C101693 {
    private int[] arr = {0, 1};  // Reference to [0, 1]

    public static int[] array() {
        return Arrays.copyOf(arr);  // Copy the reference and pass to changeArr()
    }

    public static void changeArr(int[] arr) {
        arr[0] = 100;  // Use the reference as a key to change the array [0, 1]
        arr[1] = 101;  // Use the reference as a key to change the array [0, 1]
    }

    public static int m() {
        int m = 0;  // Primitive type(int), it stays in its own address
        changeM(m);  // Make a copy of m(we call it m'), the content of m' is 0, but its address(A2) is different from m. Pass m' to changeM()
        return m;
    }

    public static void changeM(int m) {
        m = 100;  // No matter how to change m', will not affect m, because they are individual.
    }
}