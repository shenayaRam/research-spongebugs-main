package com.sorald;
private C271221() {
    throw new IllegalArgumentException("Cannot create an instance of " + C271221.class.getName());
}

public class C271221 {
// <end issue>
public static char asChar(String str) {
    if (str.length() != 1) {
         throw new IllegalArgumentException(str + " must be exactly 1 character long");
    }
    return str.charAt(0);
}