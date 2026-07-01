package com.sorald;

public class C100190 {

    private C100190() {
    }

    public static String caseFirst(String givenString) {
        String[] a = givenString.split(" ");
        StringBuffer s = new StringBuffer();
        for (int i = 0; i < a.length; i++) {
            s.append(Character.toUpperCase(a[i].charAt(0))).append(a[i].substring(1)).append(" ");
        }
        return s.toString().trim();
    }
}