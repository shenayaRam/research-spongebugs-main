package com.sorald;


import java.util.Scanner;

public class ExerciseC{
    public static void main(String[] args){
        Scanner keyboard = new Scanner(System.in);
        System.out.println("Enter the number of integers you would like to enter:");
        int numberEnter = keyboard.nextInt();
        int numbers [] = new int [numberEnter];
        for (int i = 0; i < numberEnter; i++) {
            System.out.println("Enter integer:");
            numbers[i] = keyboard.nextInt();
        }
        int maxValue = numbers[0];
        int minValue = numbers[0];
        for (int index = 1; index < numbers.length; index ++) {
            if (numbers[index] > maxValue) {
                maxValue = numbers [index];
            }
        }
        System.out.println("Print: " + maxValue);
        System.out.println("The difference between the largest and the smallest is: ");
    }

}

