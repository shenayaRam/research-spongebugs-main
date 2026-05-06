package com.sorald;
public class C41955{
public static String revSentence (String str) {
    String []     givenString = str.split(" ");
    StringBuilder result = new StringBuilder("");

    for (int i = givenString.length-1 ; i >= 0 ; i--) { 
        result.append(givenString[i]);
    }
    return result.toString();
}

}
