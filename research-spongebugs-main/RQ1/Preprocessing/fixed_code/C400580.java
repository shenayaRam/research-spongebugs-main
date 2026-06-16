package com.sorald;

public class C400580 {

    private C400580() {
        throw new IllegalStateException("Constructor is private and should not be called");
    }

    public static int stringCompare(String str1, String str2) {
        char[] charArray1 = str1.toCharArray();
        char[] charArray2 = str2.toCharArray();

        int lim = Math.min(charArray1.length, charArray2.length);

        int k = 0;
        while (k < lim) {
            if (charArray1[k] != charArray2[k]) {
                return charArray1[k] - charArray2[k];
            }
            k++;
        }
        return charArray1.length - charArray2.length;
    }
}