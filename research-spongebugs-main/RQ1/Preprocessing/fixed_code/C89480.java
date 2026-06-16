package com.sorald;
public class C89480 {
    // Hide the implicit public one from further use.
    private C89480() {}

    public static String removeHTMLTags(String original) {
        return original.replaceAll("(?s)<.+?>", "");
    }
}

This corrected code introduces a private constructor to hide the implicit public one, enhancing encapsulation and making the class more secure. The regular expression `(?s)` is used to match HTML tags as well, ensuring that they are removed from the string.