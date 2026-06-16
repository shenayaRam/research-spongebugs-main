package com.sorald;

public class C176939 {
// <end issue>
public static void getVowels(char aChar, String aString) {
    System.out.print("Your string has the following vowels: ");
    StringBuilder vowels = new StringBuilder();
    for (int i = 0; i < aString.length(); i++) {
        if ((aString.charAt(i) == 'a') || (aString.charAt(i) == 'e') || (aString.charAt(i) == 'i') || (aString.charAt(i) == 'o') || (aString.charAt(i) == 'u')) {
            if (!vowels.toString().contains(String.valueOf(aString.charAt(i))))
                vowels.append(aString.charAt(i));
        }
    }
    for (int i = 0; i < vowels.length(); i++) {
        System.out.print(vowels.charAt(i) + " ");
    }
}