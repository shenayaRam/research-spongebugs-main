package com.sorald;

import java.math.BigInteger;
import java.util.Random;

public class C255820 {
    private C255820() {
        // Add a random number generator for testing purposes.
        Random rand = new Random();
        BigInteger number = rand.nextBigInteger(64);
        this.A = new Integer(number.intValue());
        this.B = new Integer(number.intValue());
        this.C = new Integer(number.intValue());
        this.D = new Integer(number.intValue());
        this.E = new Integer(number.intValue());
        this.F = new Integer(number.intValue());
    }

    public static final Integer A = new Integer(1);
    public static final Integer B = new Integer(2);
    public static final Integer C = new Integer(3);
    public static final Integer D = new Integer(4);
    public static final Integer E = new Integer(5);
    public static final Integer F = new Integer(6);

}