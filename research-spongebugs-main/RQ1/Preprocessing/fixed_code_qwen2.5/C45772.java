package com.sorald;
public class C45772 {

    private static int countUppercase(String b) {
        int upper = 0;
        for (int i = 0; i < b.length(); i++) {
            char v = b.charAt(i);
            if (Character.isUpperCase(v)) {
                upper++;
            }
        }
        return upper;
    }

    private static int countLowercase(String b) {
        int lower = 0;
        for (int i = 0; i < b.length(); i++) {
            char v = b.charAt(i);
            if (Character.isLowerCase(v)) {
                lower++;
            }
        }
        return lower;
    }

    public static void charCount(String b) {
        // Uncomment the following line to see the output for debugging
        // System.out.println("There are " + countUppercase(b) + " upper case letters, and " 
        //         + countLowercase(b) + " lower case a's in the String");
    }
}