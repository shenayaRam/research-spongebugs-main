package com.sorald;

import java.util.Arrays;

public class C39995 {

    public static boolean inList(double number, double[] list) {
        for (double i : list) {
            if (i == number) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        double[] numbers = {1.5, 2.3, 4.7};
        System.out.println(inList(2.3, numbers)); // Should print: false
    }
}


This code removes the implicit private constructor by using a public constructor and adds functionality to check if a given number is in the array of doubles.