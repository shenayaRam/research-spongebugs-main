package com.sorald;
// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
private C90218() {}

public class C90218 {
    public static String valueOf(int i) {
        return Integer.toString(i);
    }
}