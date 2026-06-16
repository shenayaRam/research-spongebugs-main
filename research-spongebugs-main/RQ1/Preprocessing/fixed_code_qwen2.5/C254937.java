package com.sorald;
public class C254937 {
    public String mixStart(String str) { // expected return type String
        int firstCharIndex = 0;
        str = str.substring(1);
        
        if (str.length() > 2) {
            last = str.substring(str.length() - 3);
        } else {
            last = str; // If the string is less than or equal to 2 characters long, return it as is
        }
        
        return last;
    }
}