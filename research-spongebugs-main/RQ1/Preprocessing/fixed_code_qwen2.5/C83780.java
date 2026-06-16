package com.sorald;

public class C83780 {
    private C83780() {}


    private static boolean isValidInteger(String num) {
        try {
            Integer.parseInt(num);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

}