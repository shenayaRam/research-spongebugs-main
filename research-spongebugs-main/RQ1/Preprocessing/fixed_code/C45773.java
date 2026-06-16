package com.sorald;

public class C45773 {
    private C45773() {
        // Private constructor to prevent instantiation from outside the class
    }

    public static void charCount(String b) {
        int upper = 0;
        int a = 0;

        for (int i = 0; i < b.length(); i++) {
            char c = b.charAt(i);
            if (Character.isUpperCase(c))
                upper++;

            if (c == 'a')
                a++;
        }
        System.out.println("There are " + upper + " upper case letters, and " + a + " lower case a's in the String");
    }            

}