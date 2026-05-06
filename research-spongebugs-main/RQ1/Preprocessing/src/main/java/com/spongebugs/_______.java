package com.sorald;


public class _______ {

    public static void main(String[] args) {
        //call getFactorial, for example
        int result = getFactorial(2);
    }

    public static int getFactorial(int number) {
        if (number == 1) {
            System.out.println("Returned 1");
            return 1;
        } else {
            int factor = number * getFactorial(number - 1);
            System.out.println("Returned " + factor);
            return factor;
        }

    }

}

