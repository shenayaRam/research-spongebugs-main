package com.sorald;

public class C106075 {

    private C106075() {
        // Prevent instantiation
    }

    public static int count(char[] chars, char ch, int index) {
        if (index == chars.length) {
            return 0;
        }
        return (chars[index] == ch ? 1 : 0) + count(chars, ch, index + 1);
    }
}