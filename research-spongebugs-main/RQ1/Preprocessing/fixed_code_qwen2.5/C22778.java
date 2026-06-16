package com.sorald;

class C22778 {
    private C22778() {}

    static int removeBit(int x, int i)
    {
        int mask = -1 << i;
        return (x & ~mask) | ((x >>> 1) & mask);
    }
}