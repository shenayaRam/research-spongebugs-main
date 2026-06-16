package com.sorald;
public class C41958 {
    public static String revSentence(String str) {
        String[] givenString = str.split(" ");
        
        StringBuilder sb = new StringBuilder();
        for (int i = givenString.length - 1; i >= 0; i--) {
            sb.append(givenString[i]);
            if (i != 0)
        }
        
        return sb.toString();
    }
}