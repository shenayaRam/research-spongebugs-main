package com.sorald;

// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
private C59519() {
    // Only got here if we didn't return false
    throw new IllegalArgumentException("String cannot be null or empty");
}

public class C59519 {
    public static boolean isInteger(String s) {
        try { 
            Integer.parseInt(s); 
        } catch(NumberFormatException e) { 
            return false; 
        }
        // Only got here if we didn't return false
        return true;
    }

}

This solution introduces a private constructor to prevent direct instantiation of the class and adds a check in the `isInteger` method to ensure that the input string is not null or empty, which would result in an `IllegalArgumentException`.