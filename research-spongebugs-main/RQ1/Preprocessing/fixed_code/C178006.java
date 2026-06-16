package com.sorald;

public class C178006 {
    // <start issue>
    private C178006() { // <end issue>
        System.out.println("This is a private constructor.");
    }

    public static int getIndexOfFirstInt(String line) {
        char[] chars = line.toCharArray();
        for (char c : chars) {
            if (Character.isDigit(c)) {
                return line.indexOf(c);
            }
        }
        return -1;
    }
}