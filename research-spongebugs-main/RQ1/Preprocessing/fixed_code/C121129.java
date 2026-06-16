package com.sorald;

public class C121129 {
    private C121129() { /* Constructor with no explicit access */ }

    // <end issue>
    public static int max(String s) {
        s = s.replaceAll("\\D", ""); // Remove non-digit characters
        int x = s.length();  
        int y = Character.getNumericValue(s.charAt(0));

        for (int i = 1; i < x; i++) {  
             if (Character.getNumericValue(s.charAt(i)) > y){
            y=Character.getNumericValue(s.charAt(i));
         }
    }    
    return y;   
}