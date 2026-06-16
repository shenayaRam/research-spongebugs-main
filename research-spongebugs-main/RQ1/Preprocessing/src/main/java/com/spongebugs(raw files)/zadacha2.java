package com.sorald;
import java.util.Scanner;

public class zadacha2 {

    public static int getMax(int num1, int num2) {
        if (num1 > num2)
            return num1;
        else 
            return num2;
    }

    public static void main(String[] args) {
        int num1, num2, num3;
        System.out.println("Enther the num1, num2 and num3 variables");
        Scanner input = new Scanner(System.in);
        num1 = input.nextInt();
        num2 = input.nextInt();
        num3 = input.nextInt();
        System.out.println("the bigger value of the two is:" + getMax(num1, getMax( num2, num3)));
    }

}

