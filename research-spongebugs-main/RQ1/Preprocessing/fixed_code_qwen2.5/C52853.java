package com.sorald;
public class C52853{

    /**
     * Converts a character c from lowercase F to uppercase
     *
     * @param c The character to convert.
     * @return The converted character.
     */
    private static char convert(char c){
        int n = c;
        n = n - 70; // Adjust for capital F
        n = n * -1; // So earlier letters become larger numbers
        n += 48; // Adjust back to zero
        return (char)n;
    }
}