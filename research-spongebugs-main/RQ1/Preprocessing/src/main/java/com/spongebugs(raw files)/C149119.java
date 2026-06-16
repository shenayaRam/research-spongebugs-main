package com.sorald;
public class C149119{
public int findFirstLetterPosition(String input) {
    char c;
    for (int i = 0; i < input.length(); i++) {
        c = input.charAt(i);
        if ( (c >= 'a' && c <= 'z') || (c >= 'A' || c <= 'Z') ) {
            return i;
        }
    }
    return -1; // not found
}

}
