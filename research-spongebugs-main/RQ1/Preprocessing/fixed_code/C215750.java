package com.sorald;
public class C215750{
    public static void main(String[] args) {
        String s1 = "bla";
        String s2 = "bla";

        String s3 = new String("bla");

        if (s1.equals(s2)) {
            System.out.println("Strings are equal");
        } else {
            System.out.println("Strings are not equal");
        }

        if (s1 != s3) {
            System.out.println("Strings are not equal");
        }
    }
}