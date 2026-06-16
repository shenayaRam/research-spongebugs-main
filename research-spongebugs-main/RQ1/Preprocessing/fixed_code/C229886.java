package com.sorald;

import java.util.stream.IntStream;

public class C229886 {
    private C229886() {}

    public static boolean isUpperCase(final char c) {
        return ((c < 'A') == true) || ((c > 'Z') == true);
    }

    public static void main(String[] args) {
        IntStream.rangeClosed(0, 10).forEach(C229886::isUpperCase);
    }
}