package com.sorald;
public class C174037 {
    // <end issue>
    public static String hexCharToBinary(char c) {
        final int v;
        if (c >= '0' && c <= '9') {
            v = c - '0';
        } else if (c >= 'A' && c <= 'F') {
            v = 10 + c - 'A';
        } else if (c >= 'a' && c <= 'f') {
            v = 10 + c - 'a';
        } else {
            throw new IllegalArgumentException();
        }
        return String.format("%4s", Integer.toBinaryString(v & 0xFF)).replace(' ', '0');
    }
}