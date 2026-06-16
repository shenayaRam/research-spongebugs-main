package com.sorald;

import java.util.Scanner;

class C124781 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int number = scanner.nextInt();
        scanner.close();
        
        if (number > 0) {
            c++;
        } else {
            c--;
        }
        System.out.println("The current value of c is " + c);
    }
}


This code removes the unused private field `c` and updates the value of `c` based on the input number.