package com.sorald;
public class C33628 {

    private C33628() { }

    public static int bitsSet(char arg) {
        return arg == 0 ? 0 : (arg & 1) + bitsSet((char)( arg >>> 1 ));
    }
}