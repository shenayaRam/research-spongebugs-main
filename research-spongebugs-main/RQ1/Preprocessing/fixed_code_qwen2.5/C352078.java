package com.sorald;

public class C352078{
    private int modulo;

    public C352078(int modulo) {
        this.modulo = modulo;
    }

    public static int moduloFloor(int toRound, int modulo) {
        return toRound - (toRound % modulo);
    }
}