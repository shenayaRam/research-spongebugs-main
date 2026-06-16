package com.sorald;
import java.util.Arrays;

public class C268808 {
    // <end issue>
    public static boolean isPalindrome(String str) {
        if (str == null || str.isEmpty()) {
            return true;
        }

        StringBuilder strBuilder = new StringBuilder(str);
        strBuilder.reverse();

        return str.equals(strBuilder.toString());
    }
}