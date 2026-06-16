package com.sorald;

public class C207177 {
    private String str;

    // <end issue>

    public static boolean frontAgain(String str) {
        String str1 = str.substring(0, 2);
        String str2 = str.substring(str.length() - 2);
        if (str1.equals(str2)) {
            return true;
        }
        else
            return false;
    }

}