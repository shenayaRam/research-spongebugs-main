package com.sorald;

private C81475(int[] input) {
    this.input = input;
}

public class C81475 {

    public static int indexOf(int[] input, int target) {
        for (int i = 0; i < input.length; i++) {
            if (target == input[i]) {
                return i;
            }
        }
        return -1;
    }

    public static boolean contains(int[] input, int target) {
        return indexOf(input, target) >= 0;
    }
}