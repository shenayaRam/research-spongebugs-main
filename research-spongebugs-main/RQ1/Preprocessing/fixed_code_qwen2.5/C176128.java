package com.sorald;

public class C176128 {
    private C176128() {}

    static int pluss(int... v) {
        int plus = 0;
        for (int x : v) {
            plus += x;
        }
        System.out.println(plus);
        return plus;
    }
}