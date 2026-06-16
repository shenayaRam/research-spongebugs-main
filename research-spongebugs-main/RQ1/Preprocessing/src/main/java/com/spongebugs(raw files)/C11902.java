package com.sorald;
public class C11902{
            public static boolean checkIfNumber(String input) {
                try {
                    Integer in = new Integer(input);
                } catch (NumberFormatException e) {
                    return false;
                }
                return true;
            }

}
