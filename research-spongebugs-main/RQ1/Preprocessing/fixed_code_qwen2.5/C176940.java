package com.sorald;

public class C176940 {
    // <end issue>
    private C176940() {
        // Implement any necessary initialization here.
    }

    public static void getVowels(char aChar, String aString) {
        System.out.print("Your string has the following vowels: ");
        char vowels[] = {'a', 'e', 'e', 'o', 'u'};
        for (char vowel : vowels) {
            if (aString.indexOf(vowel) >= 0) {
                System.out.print(vowel + " ");
            }
        }
    }

    public static void main(String[] args) {
        C176940 c = new C176940();
        c.getVowels('A', "Hello World");
    }
}