package com.sorald;

public class C347604 {
    private int n; // Remove this "Integer" constructor (CODE_SMELL, major)

    public C347604(int n) {
        // Initialize n
        this.n = n;
    }

    public static int sumOfDigits(int n) {
        String digits = Integer.toString(n);
        int sum = 0;
        for (char c : digits.toCharArray())
            sum += c - '0';
        return sum;
    }
}