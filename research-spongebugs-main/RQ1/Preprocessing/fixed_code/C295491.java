package com.sorald;

import java.util.regex.*;

class C295491 {
    private C295491() {
        // Private constructor for hiding the implicit public constructor
    }

    public static int countChar(final String str, final char c) {
        return str.replaceAll("[^" + c + "]", "").length();
    }
}