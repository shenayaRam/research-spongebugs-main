package com.sorald;
import java.util.Scanner;

public class sumoftenIntegerInput {

    public static void main(String[] args) {
        Scanner input = new  Scanner(System.in);
        int sum = 0;
        for(int i=1; i<=10; i++){
            System.out.println("Enter integer input " + i + ":");
            int a = input.nextInt();
            sum = sum + a ;

        }
        System.out.println("Total is:" + sum );
    }
}

