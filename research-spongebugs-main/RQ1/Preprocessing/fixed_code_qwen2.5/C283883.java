package com.sorald;
public class C283883 {
// <end issue>

private C283883() {
    throw new RuntimeException("Constructor is not allowed");
}

public static boolean isPalindrome(String original) {
    StringBuilder sbOriginal = new StringBuilder();
    sbOriginal.append(original);
    StringBuilder sbReverse=sbOriginal.reverse();
    return  sbOriginal.toString().equals(sbReverse.toString());
}
}