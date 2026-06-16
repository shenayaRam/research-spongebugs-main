package com.sorald;

public class C22773 {
    // <end issue>
    public static int removeBit(int num, int index) {
        int mask = (1 << index) - 1;
        return ((num & ((~mask) << 1)) >>> 1) | (num & mask);
    }
}