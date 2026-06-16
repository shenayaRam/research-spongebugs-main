package com.sorald;

import java.util.*;

class C154948 {

    private static boolean parseExpression(int number1, String operator, int number2) {
        if ("<".equals(operator)) {
            return number1 < number2;
        } else if (">".equals(operator)) {
            return number1 > number2;
        } else if ("<=".equals(operator)) {
            return number1 <= number2;
        } else if (">=".equals(operator)) {
            return number1 >= number2;
        } else if ("==".equals(operator)) {
            return number1 == number2;
        } else { 
            throw new IllegalArgumentException("Invalid operator");
        }
    }

    private static boolean parseExpression(double number1, String operator, double number2) {
        if ("<".equals(operator)) {
            return Double.compare(number1, number2) == -1;
        } else if (">".equals(operator)) {
            return Double.compare(number1, number2) == 1;
        } else if ("<=".equals(operator)) {
            return Double.compare(number1, number2) <= 0;
        } else if (">=".equals(operator)) {
            return Double.compare(number1, number2) >= 0;
        } else if ("==".equals(operator)) {
            return Double.compare(number1, number2) == 0;
        } else if ("!=".equals(operator)) {
            return Double.compare(number1, number2) != 0;
        } else { 
            throw new IllegalArgumentException("Invalid operator");
        }
    }

    public static void main(String[] args) {
        // Example usage
        int a = 5;
        String op1 = "<";
        int b = 10;
        double op2 = 2.5;

        System.out.println(parseExpression(a, op1, b)); // Output: false
    }
}