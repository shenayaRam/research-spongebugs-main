package com.sorald;

// Package declaration is unnecessary as it's not needed for this class
public class C21648 {
    private static final int p; // Private constructor to hide the implicit public one

    // Default constructor is provided
    public C21648() {}

    // Public getter and setter methods for p
    public int getP() {
        return p;
    }

    public void setP(int value) {
        p = value;
    }
}