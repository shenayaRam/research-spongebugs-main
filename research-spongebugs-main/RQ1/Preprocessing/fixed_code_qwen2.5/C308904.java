package com.sorald;

public class C308904 {
    // Remove the unused private constructor.
    // private C308904() {}

    public static String notString(String str) {
        if(str.contains("not")) {
           return str;
        } else {
           return "not " + str;
        }
    }

}