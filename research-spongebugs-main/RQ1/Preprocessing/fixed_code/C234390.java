package com.sorald;

public class C234390 {
    // <end issue>
    static char[] convertTo3ByteArray(short s) {

        char[] ret = new char[3];
        ret[0] = (char) (s & 0xff);
        ret[1] = (char) ((s >> 8) & 0xff);
        ret[2] = (char) (0x00);

        return ret;
    }

    static int convertToShort(char[] b) {
        return ((b[0]) | (b[1] << 8) | (b[2] << 16)); // the original << 0 shift does nothing
    }
}