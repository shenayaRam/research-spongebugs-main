package com.sorald;

import java.util.Scanner;

public class Assignment2 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int count = 0;
        double[] nums = new double[100];

        for (int i = 0; i < nums.length; ++i) {
            nums[i] = scan.nextDouble();  // stores your value

            if (nums[i] == 0) {            //checks if the value in the ARRAY is 0
                break;          
            }

            count++;
        }
    }
}