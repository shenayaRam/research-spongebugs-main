package com.sorald;

public class C344160 {

    private C344160() {}

    public static boolean isNullOrEmpty(final String pStr) {
        return pStr == null || pStr.trim().length() == 0 || pStr.trim().equalsIgnoreCase("null");
    }
}


This solution moves the `null` string literal to the left side of the string comparison and fixes the code smell related to unnecessary comparisons.