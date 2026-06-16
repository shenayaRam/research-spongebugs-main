package com.sorald;

// Do not modify this line. It is used for the static analysis report.
public class C247584 {

    private C247584() {
        // This is a private constructor that cannot be instantiated directly
    }

    public static int partialSuffixMatch(CharSequence input) {
        int count = input.length();
        for (int i = 1; i < input.length(); i++) {
            for (int a = 0, b = i; b < input.length(); a++, b++) {
                if (input.charAt(a) != input.charAt(b))
                    break;
                count++;
            }
        }
        return count;
    }

}