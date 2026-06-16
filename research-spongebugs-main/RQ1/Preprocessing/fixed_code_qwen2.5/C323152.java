package com.sorald;
public class C323152{

final static String vowels = "aeiouy";
private C323152() {
    throw new AssertionError("Cannot create an instance of C323152");
}

public static int indexOfFirstVowel(String word) {
    String loweredWord = word.toLowerCase();

    for (int index = 0; index < loweredWord.length(); index++)
    {
        if (vowels.contains(String.valueOf(loweredWord.charAt(index))))
        {
            return index;
        }
    }

    // handle cases where a vowel is not found
    return -1;
}
}