package com.sorald;
public class C341356 {
    private static String origChars;

    public static void reverse() {
        if (origChars == null || origChars.length() <= 1) {
            System.out.print(origChars);
            return;
        }

        char temp = origChars.charAt(origChars.length() - 1);
        origChars = origChars.substring(0, origChars.length() - 1);
        reverse();
        System.out.print(temp);
    }
}