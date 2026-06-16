package com.sorald;

import java.util.Arrays;

public class C41955 {
    public C41955() throws IllegalArgumentException { 
        StringBuilder sb = new StringBuilder();
        String[] givenString = str.split(" ");
        for (int i = givenString.length-1 ; i >= 0 ; i--) { 
            sb.append(givenString[i]);
        }
        result = sb.toString();
    }

    public static String revSentence (String str) {
        String []     givenString = str.split(" ");
        String        result      = "";

        for (int i = givenString.length-1 ; i >= 0 ; i--) { 
            result += givenString[i];
        }
        return result;
    }

    public static void main(String[] args) {
        try {
            String sentence = "Hello World";
            System.out.println(revSentence(sentence));
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
    }
}