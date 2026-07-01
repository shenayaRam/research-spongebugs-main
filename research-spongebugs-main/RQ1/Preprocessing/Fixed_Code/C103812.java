package com.sorald;

public class C103812 {

    private C103812() {
    }

    public static String toString(Object[] array) {
        StringBuilder builder = new StringBuilder();

        for (Object o : array) {
            builder.append(o).append('\t');
        }
        return builder.toString().trim();
    }
}