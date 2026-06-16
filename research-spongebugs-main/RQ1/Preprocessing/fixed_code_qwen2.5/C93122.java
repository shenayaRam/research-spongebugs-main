package com.sorald;

public class C93122 {

    private String randomString; // Make it package-private for better encapsulation

    public C93122() {
        this.randomString = "BFEABLDEG"; // Initialize with a default string
    }

    public static boolean Checkword() {
        String word = "LABEL";
        for (int i = 0; i < word.length(); i++) {
            if (!randomString.contains(word.charAt(i))) {
                return false;
            }
            randomString = randomString.substring(0, i) + randomString.substring(i + 1);
        }
        // If we haven't returned yet, then every letter is contained
        return true;
    }

    public String getRandomString() {
        return randomString;
    }
}


This solution introduces a private constructor to encapsulate the string and provides a method `getRandomString()` to retrieve the randomly generated string. The rest of the code remains unchanged for demonstration purposes.