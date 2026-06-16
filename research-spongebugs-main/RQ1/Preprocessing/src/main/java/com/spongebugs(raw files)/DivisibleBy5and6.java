package com.sorald;
public class DivisibleBy5and6 {
    public static void main (String[] args) {

        int j = 1; 
        for (int number = 100 ; number < 1001; number++) {
            if (number % 6 == 0 || number % 5 == 0) {
                System.out.print(number + ", ");
                j++; 
            }

            if (j % 10 == 0) {// j never equals 0
                System.out.println();
                j++; 
            }
        }
    }
}

