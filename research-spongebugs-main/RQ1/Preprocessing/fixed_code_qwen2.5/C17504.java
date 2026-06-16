package com.sorald;

public class C17504 {
    // <end issue>

    public static boolean isNumeric(String str) throws NumberFormatException {
        int i = Integer.parseInt(str); 
        return i > 0 && i < 100; //Arbitrary numbers within range of int
    }
}