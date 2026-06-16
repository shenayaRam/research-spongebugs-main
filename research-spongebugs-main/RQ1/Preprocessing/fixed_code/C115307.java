package com.sorald;

public class C115307 {
    // <end issue>
    private C115307() { // <start issue>
        // Do not modify this line
    }
    
    public static boolean isInteger(String s) {
        try {
            Integer.parseInt(s); 
        } catch(NumberFormatException e) { 
            return false; 
        }
        // only got here if we didn't return false
        return true;
    }

}