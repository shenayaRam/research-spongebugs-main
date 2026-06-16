package com.sorald;
import java.util.Arrays;
import java.util.Scanner;

public class lowhighavg 
{
    private static int[] array = new int[10];
    private static int i;

    public static void main(String [] args)
    {
        // Step 1: Initialize the array with numbers from user input
        System.out.println("Enter ten numbers:");
        for (int i = 0; i < 10; i++)
        {
            array[i] = sc.nextInt();
        }

        // Step 2: Sort the array in ascending order
        Arrays.sort(array);

        // Step 3: Find and display the highest, lowest, and average numbers
        int highNumber = array[array.length - 1];
        int lowNumber = array[0];
        double averageNumber = (double) ((highNumber + lowNumber) / 2);

        System.out.println("the highest number:" + highNumber);
        System.out.println("the lowest number:" + lowNumber);
        System.out.println("the average number:" + averageNumber);
    }
}