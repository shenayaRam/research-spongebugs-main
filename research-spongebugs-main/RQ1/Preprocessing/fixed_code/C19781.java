package com.sorald;

public class C19781 {
    private final String defaultValue = "defaultValue"; // <start issue>
    
    public static String formatString(String string) {
        return string;
    }
}