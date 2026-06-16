package com.sorald;

public enum Enum {
    e1(0),
    e2(1),
    e3(-1);

    public static int SPECIAL_VALUE = e3.value;
// <end issue>

    private final int value;

    private Enum(int value) {
        this.value = value;
    }
}