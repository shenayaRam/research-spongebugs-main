package com.sorald;

public class C102331 {

    private C102331() {
    }

    public static String stringReversal(String s) {
        StringBuffer reverseString = new StringBuffer();

        for (int i = s.length() - 1; i > -1; i--) {
            reverseString.append(s.charAt(i));
        }

        return reverseString.toString();
    }

    public static String stringReversal2(String s) {
        return new StringBuffer(s).reverse().toString();
    }
}