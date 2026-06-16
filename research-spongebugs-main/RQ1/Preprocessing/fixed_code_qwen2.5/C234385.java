package com.sorald;
public class C234385 {
    // <end issue>
    static int convertToShort(byte[] b) {
        return (((b[0] & 0xFF) << 0) | ((b[1] & 0xFF) << 8) | ((b[2] & 0xFF) << 16));
    }
}