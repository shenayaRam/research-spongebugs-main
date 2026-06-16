package com.sorald;
import java.util.Arrays;

public class C273994{
static int amountOfCharsInSentence(String[] args) {
// Declare argument here -----------^^^^^^^^^^^^^
    int sum=0;
// <end issue>

    for (String s: args) {  // `args` here is the argument to *this* function
        sum+=s.length();
    }
}

public static void main(String[] args) {
    amountOfCharsInSentence(args);
    // Pass it here --------^^^^
}