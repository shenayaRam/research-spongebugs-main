package com.sorald;

public class C73093 {

    private C73093() {}

    public static boolean containsConsonants(String s) {
        for (char c : "bcdfghjklmnpqrstvwxyz".toCharArray())
            if (s.indexOf(c) >= 0) return true;
        return false;
    }
}


In the given code, the private constructor `C73093()` is making the method `containsConsonants` public, which violates best practices. The issue was that a private constructor should be declared as private to prevent external instantiation and access, which can lead to confusion about what this method represents.