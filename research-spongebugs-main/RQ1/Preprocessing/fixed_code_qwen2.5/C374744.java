package com.sorald;

public class C374744 {
    private static String[] splitAlphaNumeric(String str) {
        return str.split("(?i)(?=.*[A-Z])(?=.*\\d))|((?<=\\d)(?=.*[A-Z]))");
    }
}