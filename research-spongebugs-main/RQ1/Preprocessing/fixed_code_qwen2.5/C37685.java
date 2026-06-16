package com.sorald;
public class C37685{
private static final int MAX_LENGTH=10;
public static char[] getDigits(char[] charArray) {
    StringBuilder str = new StringBuilder(); // Use StringBuilder instead
    for (int i = 0; i < charArray.length; i++) {
        if (Character.isDigit(charArray[i])) { // Use a StringBuilder instead
            str.append(charArray[i]);
        }
    }
    return str.toString().toCharArray();
}
}