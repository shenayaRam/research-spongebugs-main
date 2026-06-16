package com.sorald;

class C128140 {
    public C128140() {
        throw new UnsupportedOperationException("This class is not intended for direct instantiation.");
    }

    public static String reversePrint(String s) {
        if (s.length() <= 1)
            return s;
        return reversePrint(s.substring(1)) + s.charAt(0);
    }
}