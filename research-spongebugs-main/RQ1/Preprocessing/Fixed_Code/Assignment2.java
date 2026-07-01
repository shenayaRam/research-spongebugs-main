package com.sorald;

import java.util.Scanner;

public class Assignment2 {
    public static void main(String[] args) {
        try (Scanner scan = new Scanner(System.in)) {
            double[] nums = new double[100];

            for (int i = 0; i < nums.length; ++i) {
                nums[i] = scan.nextDouble();

                if (nums[i] == 0) {
                    break;
                }
            }
        }
    }
}