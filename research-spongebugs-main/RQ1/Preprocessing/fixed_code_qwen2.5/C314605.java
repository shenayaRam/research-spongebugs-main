package com.sorald;

public class C314605 {

private static boolean isVowel(String line) {
    line = (line != null) ? line.trim() : "";
    if (line.length() == 1) {
        switch (Character.toUpperCase(line.charAt(0))) {
            case 'A': case 'E': case 'I': case 'O': case 'U':
                return true;
        }
    }
    // Add this line to fix the issue
    return false; // Fixing issue: The method should check if the character is not a vowel
}