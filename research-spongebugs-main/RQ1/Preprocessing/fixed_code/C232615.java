package com.sorald;

public class C232615 {

    private C232615() {
        // Constructor implementation
    }

    public static String pad(String input, char with, int desiredLength) {
        if (input.length() >= desiredLength) {
            return input;
        }
        StringBuilder output = new StringBuilder(desiredLength);
        for (int i = input.length(); i < desiredLength; i++) {
            output.append(with);
        }
        output.append(input);

        return output.toString();
    }
}