package com.sorald;

public class C264133 {
    private static boolean isProperlyNested(String toTest) {
        int countOpen = 0;
        for (char c : toTest.toCharArray()) {
            if (c == '{') {
                countOpen++;
            } else if (c == '}') {
                countOpen--;
                if (countOpen < 0) return false;
            }
        }
        return countOpen == 0;
    }

    public static void main(String[] args) {
        // Test the isProperlyNested method
        String testString = "{{{{";
        boolean result = isProperlyNested(testString);
        System.out.println(result ? "Correct" : "Incorrect");
    }
}