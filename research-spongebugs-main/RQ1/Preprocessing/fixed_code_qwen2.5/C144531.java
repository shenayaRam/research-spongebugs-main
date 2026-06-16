package com.sorald;

public class C144531 {
    private C144531() {}

    public static boolean s(int... a) {
        for (int i : a) {
            if (i < 10 || i > 20) {
                return false;
            }
        }
        return (a.length > 0);
    }

}