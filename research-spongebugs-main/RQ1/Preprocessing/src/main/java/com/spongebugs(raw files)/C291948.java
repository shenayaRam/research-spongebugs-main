package com.sorald;
public class C291948{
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

}
