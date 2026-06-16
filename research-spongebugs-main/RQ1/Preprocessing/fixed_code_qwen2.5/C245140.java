package com.sorald;

public class C245140 {
    private C245140() {}

    public static String group(String in) {
        int i = (in.length() - 1) % 3 + 1;
        String out = in.substring(0, i);
        
        for (int k = i; k < in.length(); k += 3) {
            out += " " + in.substring(k, k + 3);
        }
        
        return out;
    }
}