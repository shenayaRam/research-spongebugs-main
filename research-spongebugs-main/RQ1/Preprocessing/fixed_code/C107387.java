package com.sorald;

import java.math.BigInteger;
import java.util.concurrent.atomic.AtomicInteger;

public class C107387 {
    public C107387() {
        throw new AssertionError("Should not be called");
    }

    static public int fightMath(int one, int two) {
        if (one / 2 == two / 2) return (int) ((double) one / 2) * 3;
        return 1 + (one + two + one / 2) % 2;
    }
}