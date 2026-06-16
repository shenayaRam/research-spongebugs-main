package com.sorald;
public class C394280 {

    // Private constructor to hide the implicit public one.
    private C394280() {
        // No need for initialization in a private constructor
    }

    public static void checkVowelsAndConsonants(String s) {
        // Remove spaces from the string if present
        String cleanString = s.replace(" ", "");
        
        System.out.println("Vowel Count: " + 
                    (cleanString.length() - cleanString.toLowerCase().replaceAll("a|e|i|o|u", "").length()));
        
        // Also eliminate spaces, if any for the consonant count
        System.out.println("Consonant Count: " + 
                    (cleanString.replaceAll("a|e|i|o| |u", "").length()));
    }
}