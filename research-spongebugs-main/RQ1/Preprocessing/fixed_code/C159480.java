package com.sorald;

public class C159480 {
    // <end issue>
    public static int howManyChar(String s, char c) {
        if (s.length() == 0)
            return 0;
        return s.charAt(0) == c ? 1 : 0 + howManyChar(s.substring(1), c);
    }
}