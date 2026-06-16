package com.sorald;

public class C195781 {

    private C195781() {
    }

    public static String prefix(String s) {
        return s.replaceFirst("^(\\d+|\\pL+|).*$", "$1");
    }
}