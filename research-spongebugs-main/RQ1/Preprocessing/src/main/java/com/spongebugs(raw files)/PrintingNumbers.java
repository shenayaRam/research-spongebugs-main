package com.sorald;
public class PrintingNumbers {
    public static void main(String[] args) {
        int i = 1;
        double d = 1;
        System.out.println("printing integer: " + i);
        System.out.println("printing double: " + d + " (not what you want)");
        System.out.println("printing casted double: " + (int) d);
    }
}

