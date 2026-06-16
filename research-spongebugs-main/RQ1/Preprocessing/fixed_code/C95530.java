package com.sorald;
import java.util.HashSet;

public class C95530 {
    private static HashSet<String> duplicates = new HashSet<>();
    public static String[] noDups(String[] myArray) {
        int dups = 0; // represents number of duplicate numbers

        for (int i = 1; i < myArray.length; i++) {
            if (!duplicates.add(myArray[i])) {
                dups++; // increment the count of duplicates
            }
        }

        // create return array (with no duplicates) 
        // and subtract the number of duplicates from the original size (no NPEs)
        String[] returnArray = new String[myArray.length - dups];

        for (int i = 0; i < myArray.length; i++) {
            if (!duplicates.add(myArray[i])) { // check if the current element is a duplicate
                continue; // skip duplicates
            }
            returnArray[i] = myArray[i]; // add to return array
        }

        return returnArray; // return the ordered, unique array
    }
}