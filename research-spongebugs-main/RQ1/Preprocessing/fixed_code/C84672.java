package com.sorald;
public class C84672{
    private boolean isDaphne;

    public C84672() {
    }

    static boolean isDaphne(char [] input) {
       return new String(input).contains("0000");
    }
}