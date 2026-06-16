package com.sorald;
public class C52522 {
    private int number; // Private field for storing the number

    // Constructor with initial value
    public C52522(int number) {
        this.number = number;
    }

    // Method to check if the string contains a specific digit
    public static boolean containsDuplicate(String str, int number) {
        return str.indexOf(number) != str.lastIndexOf(number);
    }
}