package com.sorald;

class C19784 {
    private final String formatString(String s) {
        return s.replaceAll("\u00F7", "/").replaceAll("\u00D7", "*");
    }
}