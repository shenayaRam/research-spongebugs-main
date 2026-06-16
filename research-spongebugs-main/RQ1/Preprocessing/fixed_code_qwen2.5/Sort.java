package com.sorald;

import java.util.Arrays;

public class Sort {
    private int[] lst;

    public Sort(int[] lst) {
        this.lst = lst;
    }

    public void sort(int[] a) {
        Arrays.sort(a);
    }

    @Override
    public String toString() {
        return Arrays.toString(lst);
    }
}