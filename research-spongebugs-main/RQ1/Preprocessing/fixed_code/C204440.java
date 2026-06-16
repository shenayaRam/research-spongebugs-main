package com.sorald;
import java.util.Arrays;

class C204440 {
    private C204440() {}

    public static void go(int n) {
        int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            array[i] = i * 2;
        }
        Arrays.stream(array).forEach(System.out::println);
    }

    public static void main(String[] args) {
        C204440 c204440 = new C204440();
        c204440.go(10);
    }
}