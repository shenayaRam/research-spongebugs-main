package com.sorald;

public class C179214 {
    private final int[] list;

    public C179214(int[] list) {
        this.list = list;
    }

    public static boolean isUnique(final int[] list) {
        for (int i = 0; i < (list.length - 1); i++)
            for (int j = (i + 1); j < list.length; j++)
                if (list[i] == list[j])
                    return false;
        return true;
    }
}