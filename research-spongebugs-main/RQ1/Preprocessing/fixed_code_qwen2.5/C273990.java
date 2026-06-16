package com.sorald;

public class C273990 {

    public static int amountOfCharsInSentence(String[] args) {
        // <start issue>
        int sum = 0;
        // <end issue>

        for (String s : args) {
            sum += s.length();
        }

        return sum;
    }

    public static void main(String[] args) {
        amountOfCharsInSentence(args);
    }
}