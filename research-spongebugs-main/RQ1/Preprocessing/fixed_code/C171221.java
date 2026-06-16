package com.sorald;

// Output must be clean Java code that compiles.
import java.util.Arrays;

public class C171221 {
    private C171221() {
        // Private constructor
    }

    public static String word(int num, String words) {
        // Split words string into array by the spaces
        String[] wordArray = words.split(" "); // or = words.split("\\s+");

        // If the number is within the range
        if (num > 0 && num <= wordArray.length) {
            return wordArray[num - 1]; // Return the word from the word array
        } else { // The number is not within the range of words
            return null;
        }
    }

    public static void main(String[] args) {
        // Test cases
        System.out.println(word(3, "hello")); // Should print "o"
        System.out.println(word(-1, "hello")); // Should print null
        System.out.println(word(4, "world")); // Should print "world"
    }
}