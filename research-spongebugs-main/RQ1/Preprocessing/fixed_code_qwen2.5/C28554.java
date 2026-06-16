package com.sorald;

import java.util.Scanner;

class C28554 {
    private C28554() {
        // Private constructor not necessary as it is implicitly public
    }

    public static boolean isPalindrome(String word) {
        if (word.length() < 2) {
            return true;
        } else if (word.charAt(0) == word.charAt(word.length() - 1)) {
            return isPalindrome(word.substring(1, word.length() - 1));
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        boolean result = isPalindrome(input);
        System.out.println("Is the word a palindrome? " + result);
        scanner.close();
    }
}


This code has been corrected by adding a private constructor to hide the implicit public one.