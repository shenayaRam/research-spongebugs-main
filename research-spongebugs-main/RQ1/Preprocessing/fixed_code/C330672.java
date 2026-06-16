package com.sorald;
public class C330672 {
    private C330672() { // Hide implicit public constructor
        throw new AssertionError("Constructor is not allowed");
    }

    public static String swap(String src, String s1, String s2) {
        StringBuilder sb = new StringBuilder(src);
        int i1 = src.indexOf(s1);
        int i2 = src.indexOf(s2);

        sb.replace(i1, i1 + s1.length(), s2); // Replace s1 with s2
        if (i1 < i2)
            i2 += s2.length() - s1.length();
        sb.replace(i2, i2 + s2.length(), s1); // Replace s2 with s1

        return sb.toString();
    }
}


This solution introduces a private constructor to prevent the implicit public one. The `replace` method is used to swap substrings in the string buffer and adjust the positions of the substring that were swapped if necessary.