package com.sorald;

public class C106075 {
    // Test for terminating condition
    private C106075() {
        // Implementation not needed for this class.
    }

    public static int count(char[] chars, char ch, int index) {
        // Test for terminating condition
        if (index == chars.length) {
            return 0;
        }
        // return 1 if ch matches (0 otherwise) plus count from the remaining input
        return (chars[index] == ch ? 1 : 0) + count(chars, ch, index + 1);
    }

}