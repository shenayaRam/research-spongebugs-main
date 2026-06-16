package com.sorald;

public class C326921 {

    private C326921(int[] stare) {
        this.stare = stare;
    }

    public static int[] tranzitie(int[] stare, int x, int y) {
        int[] copy = stare.clone();
        copy[x] = y;
        return copy;
    }
}