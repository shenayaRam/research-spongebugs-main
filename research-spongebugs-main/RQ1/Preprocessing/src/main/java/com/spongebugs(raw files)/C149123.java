package com.sorald;
public class C149123{
public int findFirstLetterPosition(String input) {
    for (int i = 0; i < input.length(); i++) {
        if (Character.isAlphabetic(input.charAt(i))) {
            return i;
        }
    }
    return -1; // not found
}

}
