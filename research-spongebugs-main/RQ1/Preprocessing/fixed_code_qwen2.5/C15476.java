package com.sorald;
public class C15476 {
    public static void main(String[] args) {
        String word = "square";
        String output = word + "\n"; // Initialize with the word

        for (int i = 0; i < word.length() - 2; i++) { // From '1' to 'length - 1' because we don't want to iterate over the first and last characters
            output += word.charAt(i);
        }

        for (int j = 0; j < word.length() - 2; j++) {
            output += " ";
        }

        for (int k = word.length() - 1; k >= 0; k--) { // Add word in reverse
            output += word.charAt(k);
        }

        System.out.println(output);
    }
}