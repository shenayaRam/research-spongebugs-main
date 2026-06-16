package com.sorald;
import java.util.Arrays;
import java.util.Scanner;

public class Numerical {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Please enter 5 numbers one after another");

        int[] inputs = new int[5];

        for (int i = 0; i < inputs.length; i++) {
            inputs[i] = scan.nextInt();
        }

        Arrays.sort(inputs);

        System.out.println("The highest number is " + inputs[inputs.length - 1]);
    }

}   

