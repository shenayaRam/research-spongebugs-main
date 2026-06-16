package com.sorald;
public class C159478 {
    // <end issue>
    public static int count(String line, char p) {
        return line.isEmpty() ? 0 : count(line.substring(1), p) + (line.charAt(0) == p ? 1 : 0);
    }
}