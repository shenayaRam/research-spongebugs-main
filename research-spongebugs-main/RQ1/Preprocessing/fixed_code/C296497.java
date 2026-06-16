package com.sorald;

public class C296497 {

    public C296497() {
        // This is a private constructor. Do not add an explicit public one.
        throw new UnsupportedOperationException("This constructor should never be called.");
    }

    public static void main(String[] args) {
        // Initialize a new integer array of size args.length
        int[] add = new int[args.length];

        // something is missing in here!
        for (int j = 0; j < args.length; j++) {
            add[j] = Integer.parseInt(args[j]);
        }
        // Missing end

        int sum = 0;
        for (int i = 1; i < add.length; i++) {
            sum += add[i];
        }
        System.out.println(sum);
    }
}