package com.sorald;

public class C389789 {
    public static void main(String[] args) {
        long n = 1000 - 999;
        
        if (n < 0) {
            throw new ArithmeticException("Cannot subtract a negative number from a positive number.");
        }
        
        String s = String.format("%04d", n);
    }
}