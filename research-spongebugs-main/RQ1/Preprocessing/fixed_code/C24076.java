package com.sorald;

public class C24076 {

    // <end issue>
    private static boolean contains(int[] numbers, int num) {
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == num) {
                return true;
            }
        }
        return false;
    }

}