package com.sorald;

import java.util.Arrays;

public class C209220 {
    private C209220() {}

    public static String nullToEmptyString(String str) {
        return str == null ? "" : str;
    }

    public static void main(String[] args) {
        String result = nullToEmptyString(null);
        System.out.println(result); // <end issue>
    }
}