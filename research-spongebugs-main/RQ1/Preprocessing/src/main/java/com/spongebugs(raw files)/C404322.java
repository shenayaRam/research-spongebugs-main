package com.sorald;
public class C404322{
   public String isFirstBeforeSecond_onlyLetters(String first, String second) {

        int loopLength = 0;
        if (first.length() < second.length()) {
            loopLength = first.length();
        } else if (first.length() == second.length()) {
            loopLength = first.length();
        } else if (first.length() > second.length()) {
            loopLength = second.length();
        }

        for (int i = 0; i < loopLength; i++) {
            if (first.toUpperCase().charAt(i) < second.toUpperCase().charAt(i)) {
                return "firstBeforeSecond";
            }
            if (first.toUpperCase().charAt(i) > second.toUpperCase().charAt(i)) {
                return "firstAfterSecond";
            }
        }

        if (first.length() < second.length()) {
            return "firstBeforeSecond: secondMoreChars";
        } else if (first.length() == second.length()) {
            return "equal";
        } else {
            return "firstAfterSecond: firstMoreChars";
        }
    }

}
