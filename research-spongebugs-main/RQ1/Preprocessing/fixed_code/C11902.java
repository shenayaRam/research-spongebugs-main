package com.sorald;

public class C11902 {
    private C11902() {}

    // <end issue>
    public static boolean checkIfNumber(String input) {
        try {
            Integer in = new Integer(input);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
        return true;
    }

}