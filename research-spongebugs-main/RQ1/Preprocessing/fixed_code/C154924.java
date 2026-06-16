package com.sorald;

public class C154924 {
    public static boolean isNumber(String string) throws NumberFormatException {
        try {
            double d = Double.parseDouble(string);  
            return true;  
        } catch (NumberFormatException e) {
            return false;  
        }
    }

}