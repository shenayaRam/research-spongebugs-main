package com.sorald;

public class C219435{
    // <end issue>

    private C219435() {
        throw new UnsupportedOperationException("This constructor is not allowed");
    }

    public static int mapInteger( int value ) {

        value *= 1664525;
        value += 1013904223;
        value ^= value >>> 12;
        value ^= value << 25;
        value ^= value >>> 27;
        value *= 1103515245;
        value += 12345;

        return value;
    }
}