package com.sorald;

public class C179391 {

    public static boolean contains(int[] first, int[] second) {
        int secondCount = 0; // Indicates where to start on second array

        if (first.length < second.length) { // If second array is longer than first
            return false;
        }

        for (int i=0; i<first.length; i++) { // goes through each element in first array
            if (first[i] == second[secondCount]) { // If elements match 
                secondCount++; // increment by one and move onto next elem on second
                if (secondCount == second.length) { // If complete match
                    return true;
                }
            } else { // resets count
                secondCount = 0;
                i--;          //ADD THIS
            }
        }
        return false;
    }

}