package com.sorald;

import java.util.Scanner;

class C295949 {
    private C295949() {}

    public static double areaCalc(double n) {
        return n * n * 3.14;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        double n = scanner.nextDouble();
        double area = areaCalc(n);
        System.out.println("The area is: " + area);
    }
}