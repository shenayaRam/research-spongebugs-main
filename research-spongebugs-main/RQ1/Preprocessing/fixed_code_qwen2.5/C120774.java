package com.sorald;

public class C120774 {
    private C120774() {}

    public static void SelectionSort(int[] numbers) {
        int tempVar = 0;

        for (int i = 0; i < numbers.length; i++) {
            for (int j = 1; j < numbers.length - i; j++) {
                if (numbers[j - 1] > numbers[j]) {
                    tempVar = numbers[j - 1];
                    numbers[j - 1] = numbers[j];
                    numbers[j] = tempVar;
                }
            }
        }
    }
}