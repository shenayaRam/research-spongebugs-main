package com.sorald;

public class FactorialCalculator {

    public static void main(String[] args) {
        //call getFactorial, for example
        int result = getFactorial(2);
    }

    public static int getFactorial(int number) {
        if (number == 1) {
            System.out.println("Returned 1");
            return 1;
        } else {
            int factorial = number * getFactorial(number - 1);
            System.out.println("Returned " + factorial);
            return factorial;
        }

    }
}