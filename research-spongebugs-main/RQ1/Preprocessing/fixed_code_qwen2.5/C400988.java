package com.sorald;

public class C400988 {

    private C400988() {
        throw new UnsupportedOperationException("This constructor is not supported.");
        // </end issue>
    }

    public static boolean isBlankString(String pString) {
        int strLength;
        if (pString == null || (strLength = pString.length()) == 0)
            return true;
        for (int i = 0; i < strLength; i++)
            if (!Character.isWhitespace(pString.charAt(i)))
                return false;
        return false;
    }
}