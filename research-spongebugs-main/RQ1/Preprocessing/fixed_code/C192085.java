package com.sorald;

public class C192085 {
    private C192085() { } // <end issue>

    public static boolean isNumeric(String str) {
        try {
            double d = Double.parseDouble(str);
            return true;
        } catch(NumberFormatException nfe) {
            return false;
        }
    }
}