package com.sorald;
public class C314436 {
    // Remove commas from string and round to int. (CODE_SMELL, minor)
    public static int parseStringToInt(String s) {
        return (int)Math.round(Double.parseDouble(s.replaceAll(",", "").trim()));
    }
}