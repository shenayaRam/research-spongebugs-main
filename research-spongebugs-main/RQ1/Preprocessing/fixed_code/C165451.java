package com.sorald;

import java.util.Scanner;

public class C165451{
    public static void main(String [] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int inputNumber = scanner.nextInt();
        
        if (inputNumber >= 0)
        {
            System.out.println("You entered a positive integer: " + inputNumber);
        }
        else
        {
            System.out.println("You entered a negative integer.");
        }

        scanner.close();
    }
}