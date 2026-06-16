package com.sorald;

import java.util.Scanner;

public class Q3_201303719 {

    public static void main(String[] args) {

        Scanner input = new Scanner (System.in);
        int num; int count=0;

        System.out.println("Enter the players' numbers");
        num = input.nextInt();

        while((num != 0) && (num < 31)&& (num%2==0)|| (num%3==0)) {
            count++; 
        }
        // The braces added above are required for the while loop and will keep your program
        // from not outputting your results.

        System.out.println(count+ " players can be goalkeepers.\n");

    }

}

