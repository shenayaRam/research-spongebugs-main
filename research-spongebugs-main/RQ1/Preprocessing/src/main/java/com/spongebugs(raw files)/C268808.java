package com.sorald;
public class C268808{
static boolean isPalindrome(String str) {
    StringBuilder strBuilder = new StringBuilder(str);
    strBuilder = strBuilder.reverse();

    return str.equals(strBuilder.toString());
}

}
