package com.sorald;

public class C127484 {
    // <end issue>

    private C127484() { // <start issue>
        throw new UnsupportedOperationException("This is an immutable class and cannot be instantiated.");
    }

    public static String columnName(int index) {
        StringBuilder s = new StringBuilder();
        while (index >= 26) {
            s.insert(0, (char) ('A' + index % 26));
            index = index / 26 - 1;
        }
        s.insert(0, (char) ('A' + index));
        return s.toString();
    }
}