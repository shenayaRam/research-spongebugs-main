package com.sorald;

// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C4784 {
    private String str;

    public C4784(String str) {
        this.str = str;
    }

    public static String reverseWord(String str) {
        int len = str.length();
        String reverse = "", temp = " ";

        for (int i = 0; i < len; i++) {
            if (str.charAt(i) != ' ') {
                temp += str.charAt(i);
            } else if (str.charAt(i) == ' ') || i == len) {
                if (i + 1 < len) {
                    for (int j = temp.length() - 1; j >= 0; j--) { // reverse
                        reverse += temp.charAt(j);
                    }
                    temp = " ";
                } else {
                    temp = "";
                }
            }
        }
        for (int j = temp.length() - 1; j >= 0; j--) { // reverse
            reverse += temp.charAt(j); // append in reverse
        }
        return reverse;
    }
}