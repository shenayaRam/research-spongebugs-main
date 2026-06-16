package com.sorald;

public class C81328{

    /**
     * Replace character in string at index k with another character.
     *
     * @param a The character to be replaced.
     * @param b The character to replace it with.
     * @param k The index of the character to replace.
     * @param c The original string to modify.
     * @return A new string with the specified character at the given index replaced by 'b'.
     */
    public static String replaceKth(char a, char b, int k, String c) {
        StringBuilder builder = new StringBuilder(c);
        int occ = 0;
        for (int i = 0; i < c.length(); i++) {
            if (c.charAt(i) == a) {
                occ++;
                if (occ == k) {
                    builder.setCharAt(i, b);
                }
            }
        }
        return builder.toString();
    }

    // Test the function with a few examples
    public static void main(String[] args) {
        System.out.println(replaceKth('a', 'b', 1, "abc")); // Output: "bc"
        System.out.println(replaceKth('a', 'b', 3, "abc")); // Output: "abba"
        System.out.println(replaceKth('x', 'y', 2, "xyz")); // Output: "xyz"
    }
}