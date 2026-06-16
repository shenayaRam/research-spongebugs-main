package com.sorald;

import java.util.ArrayList;
import java.util.List;

public class C206938 {
    public C206938() {
        // Code that should not be executed
    }

    /**
     * Counts the occurrences of a specific character in a string.
     *
     * @param c The character to count.
     * @return The number of times the character occurs in the string, or -1 if it is not found.
     */
    static int count(char c) {
        for (int i=0x33; i<0x40; i++){
            if (c == i)
                return i;
        }

        return -1;
    }
}