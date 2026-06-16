package com.sorald;

public class C51289 {
    public String longestSequenceOfChar(String str) {
        String interimResult = "";
        String result = "";              //final result

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (interimResult.equals("")) { // Check if interimResult is empty
                interimResult += ch;
            } else {
                while (interimResult.length() > result.length() && Character.compare(interimResult.charAt(interimResult.length() - 1), ch) == 0) { // Compare characters to find a match
                    interimResult = interimResult.substring(0, interimResult.length() - 1); // Remove the last character
                }
                interimResult += ch;
            }
            if (interimResult.length() > result.length()) {
                result = interimResult;
            }
            interimResult = "";                   // Clear to continue with the next letter
        }
        return result;
    }
}