package com.sorald;
public class C291948{
// <end issue>
private C291948() {
    throw new AssertionError("This is an illegal attempt to instantiate a static inner class.");
}

public static boolean CheckInputCorrect(String input) {
    final int len = input.length();
    for (int i = 0; i < len; i++) {
        final char c = input.charAt(i);
        if (c != '1' && c != '0') {
            return false;
        }
    }
    return true;
}


This code has been corrected by adding a private constructor to hide the implicit public one, which is not a common or correct pattern in Java.