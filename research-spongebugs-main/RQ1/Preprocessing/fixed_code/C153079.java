package com.sorald;

import java.io.File;

public class C153079 {
    private C153079() {}

    // <end issue>
    private static volatile boolean someFlag;
    // <end issue>

    public static void main(String[] args) {
        if (someFlag) {
            // Your code here
        }
    }
}