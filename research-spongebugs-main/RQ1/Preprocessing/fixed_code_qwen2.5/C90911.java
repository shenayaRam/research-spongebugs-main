package com.sorald;

public class C90911 {
    private String s; // Make sure private field is not exposed

    public static String capitalizeFirstLetter(String s) {
        StringBuilder sb = new StringBuilder(); // use a StringBuilder to construct the output
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i); // get current character
            if (Character.isLetter(c)) { // if character is a letter
                sb.append(Character.toUpperCase(c)); // capitalize it
                sb.append(s.substring(i + 1)); // append the rest of the string
                return sb.toString(); // return result
            } else {
                sb.append(c); // if character is not a letter, append character
            }
        }
        return sb.toString(); // return result
    }

    // Set the private field s after initialization
    public C90911(String s) {
        this.s = s;
    }
}