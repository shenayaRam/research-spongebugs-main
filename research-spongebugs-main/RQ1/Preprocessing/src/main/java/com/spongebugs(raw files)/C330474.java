package com.sorald;
public class C330474{
 public static void main(String[] args) {
        String str = "Hello bye";
        System.out.println("Length of Input String = " + str.length() + " for String = " + str);
        System.out.println("Length of Input String with space removed = " + str.replace(" ", "").length() + " for String = "
                + str.replace(" ", ""));
        int numOfWords = str.length() - str.replace(" ", "").length();
        System.out.println(numOfWords);
    }

}
