package com.sorald;

public class C230264 {
    protected C230264() {}

    static int toChars(long num, byte[] buffer) {
        if (num < 0) throw new IllegalArgumentException();
        int length = 0;
        do {
            buffer[length++] = (byte)(num % 10 + '0');
        } while ((num /= 10) != 0);
        for (int i = 0, mid = length >> 1, j = length - 1; i < mid; i++, j--) {
            byte tmp = buffer[i];
            buffer[i] = buffer[j];
            buffer[j] = tmp;
        }
        return length;
    }

}