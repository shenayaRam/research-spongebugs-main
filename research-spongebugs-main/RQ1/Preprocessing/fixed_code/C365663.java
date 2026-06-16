package com.sorald;

private C365663() {
    // Constructor body omitted for brevity
}

public class C365663 {
    public static String[] reverseString(String[] words) {
        String[] t = new String[words.length];
        for (int i = 0; i < words.length; i++) {
            t[i] = new StringBuffer(words[i]).reverse().toString();
        }
        return t;
    }
}