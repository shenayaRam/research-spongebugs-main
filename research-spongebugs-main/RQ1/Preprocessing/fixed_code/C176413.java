package com.sorald;

public class C176413 {
    private String[] input; // Private field

    // Constructor to initialize the array
    public C176413(String[] input) {
        this.input = input;
    }

    public static boolean isPalindrome(String[] input) {
        for (int i=0; i<input.length; i++) { // Checks each element
            if (!input[i].equals( input[input.length-1-i])) {
                return false; // If a single instance of non-symmetry
            }
        }
        return true; // If symmetrical, only one element, or zero elements
    }

    // Main method to test the isPalindrome function
    public static void main(String[] args) {
        String[] test1 = {"A man, a plan, a canal Panama"};
        String[] test2 = {"Hello", "World"};

        System.out.println(isPalindrome(test1)); // true
        System.out.println(isPalindrome(test2)); // false
    }
}