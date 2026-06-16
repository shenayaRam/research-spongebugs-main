package com.sorald;

private C290381() {}

public class C290381 {
    // <end issue>
    public static int parseStrToInt(String str) {
        if (str.matches("\\d+")) {
            return Integer.parseInt(str);
        } else {
            return 0;
        }
    }

}