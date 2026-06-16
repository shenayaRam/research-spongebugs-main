package com.sorald;

// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C384863 {
    private C384863() {}

    public static int getDataLengthUnsigned(final int maxValue) {
        int ret = 1;
        while ((1 << (ret * 7)) <= maxValue) ret++;
        return ret;
    }
}