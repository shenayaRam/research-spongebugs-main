package com.sorald;
public class C328273{
    private C328273() {
        System.out.println("This is a private constructor.");
    }

    public static void subStrings(String s) {
        int i = s.toLowerCase().indexOf('a');

        if (i >= 0) {
            System.out.println(s.substring(0, i));

            if (i + 1 < s.length()) {
                subStrings(s.substring(i + 1));
            }
        }
    }

}