package com.sorald;

public class C235422 {
    private double max;

    public C235422() {
        max = numbers[0];
    }

    public static double max(Double... numbers) {
        double max = numbers[0];

        for(int i = 0; i < numbers.length; i++) {
            if(numbers[i] > max){
                max = numbers[i];
            }
        }

        return max;
    }
}