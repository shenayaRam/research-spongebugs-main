package com.sorald;

public class C104080 {
    private C104080() {
        // Prevent instantiation
    }

    private static byte[] hexStringToBytes(final String input) {
        final int len = input.length();
        if (len % 2 != 0) {
            throw new IllegalArgumentException();
        }

        final byte[] ret = new byte[len / 2];
        int offset = 0;

        for (int i = 0; i < ret.length; i++) {
            ret[i] = (byte) Integer.parseInt(input.substring(offset, offset + 2), 16);
            offset += 2;
        }

        return ret;
    }
}