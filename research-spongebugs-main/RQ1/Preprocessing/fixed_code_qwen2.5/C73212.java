package com.sorald;
public class C73212 {
    public String reverse(String s) {
        StringBuilder reversed = new StringBuilder(); // Use StringBuilder for more efficient string manipulation
        for (int i = 0; i < s.length(); i++) { // Perform the following until count i is as long as string s
            char thisCharacterInTheString = s.charAt(i); // For i==0 returns first character in passed String
            reversed.append(thisCharacterInTheString); // Append character to StringBuilder
        }
        return reversed.toString();
    }
}