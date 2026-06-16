package com.sorald;

public class C236712 {
    private static int tenToPower(int power) {
        int result = 1;
        for (int p = 0; p < power; p++)
            result *= 10;
        return result;
    }
}