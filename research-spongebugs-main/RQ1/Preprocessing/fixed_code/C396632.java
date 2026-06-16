package com.sorald;

public class C396632{

    /**
     * Count the number of times the string contains the substring "hi".
     *
     * @param str The string to search within.
     * @return The number of occurrences of "hi" in the string.
     */
    public static int countHi(String str) {
        if (str.length() > 0) {
            return countHi(str.replaceFirst("hi", ""));
        }
        return 0;
    }

    public static void main(String[] args) {
        String testStr = "hello hi there";
        System.out.println(countHi(testStr)); // Expected output: 2
    }
}