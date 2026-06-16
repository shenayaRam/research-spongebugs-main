package com.sorald;
public class C378048{
public static double countDistinctString(String[] array) {
    int distinctStrings = 0; 

    for (int j = 0; j < array.length; j++) { 
        String currentString = array[j]; 
        boolean seenThisStringBefore = false; 

        for (int i = 0; i < j; i++){ 
            if (currentString.equals(array[i])) { 
                seenThisStringBefore = true;
                break;
            } 
        }

        if (!seenThisStringBefore) { 
            distinctStrings++; 
        } 
    }

    return distinctStrings; 
}

}
