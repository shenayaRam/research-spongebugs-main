package com.sorald;

public class C247618 {
    // <start issue>
    private C247618() {
    }

    public static boolean find() {
        String s = "Hello";
        char[] find = new char[]{'e', 'o', 'd'};

        for (int i = 0; i < s.length(); i++) {
            for (int j = 0; j < find.length; j++) {
                if (s.charAt(i) == find[j]) {
                    return true;
                }
            }
        }
        return false;
    }

    // <end issue>
}