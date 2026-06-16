package com.sorald;

public class C80540 {
    // Private constructor to hide the implicit public one. (CODE_SMELL, major)
    private C80540() {}

    public static boolean isPositive(int v) {

        return (((v != 0) ? 1 : 0 )| (v >> (Integer.SIZE - 1))) != -1;
    }
}