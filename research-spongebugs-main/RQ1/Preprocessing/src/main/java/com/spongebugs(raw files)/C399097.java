package com.sorald;
public class C399097{
public static boolean isPaladrome(int mNumber) {
    String numToString = String.valueOf(mNumber);
    int sLength = numToString.length();
    int midPoint = sLength / 2;
    return (new StringBuilder(numToString.substring(0, midPoint)).reverse()
            .toString()).equals(numToString.substring(sLength - midPoint));
}

}
