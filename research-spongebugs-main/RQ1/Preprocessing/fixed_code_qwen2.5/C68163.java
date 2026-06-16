package com.sorald;
public class C68163 {
    public static void main(String[] args) {
        String input = "1234.56";
        String str = ".";
        float result = 0;
        int j = 3; // This is used for multiplication by 10^j

        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) != str.charAt(0)) {
                try {
                    char m = input.charAt(i); // Convert String to Character
                    float x = (float) input.charAt(i); // Getting the ASCI value
                    // Now, x converted to the real float value
                    result = result + (x * Math.pow(10, j)); // Multiplication Operation for conversion
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input format. Please enter a numeric string.");
                    return;
                }
            } else {
                System.out.println("Welcome to my World");
            }
        }

        System.out.println("Result after the conversion: " + result);
    }
}