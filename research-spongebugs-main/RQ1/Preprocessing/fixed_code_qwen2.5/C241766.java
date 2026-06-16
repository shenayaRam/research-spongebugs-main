package com.sorald;

public class C241766 {
    private C241766() {
        throw new IllegalStateException("Cannot instantiate an instance of this class.");
    }

    public static String extractPayload(String a, String tag) {
        if (a == "" || a == null) {
            return a;
        }
        String beginTag = "<" + tag + ">";
        int i = a.indexOf(beginTag);
        int l = endTag.length();
        j = a.indexOf(endTag);
        if (i >= 0 && i < j) {
            a = a.substring(i, j + l);
        }
        return a;
    }
}