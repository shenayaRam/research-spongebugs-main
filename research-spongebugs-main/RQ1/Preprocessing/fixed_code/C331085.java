package com.sorald;

public class C331085 {
private C331085() {
    if (this == null) {
        throw new IllegalStateException("This instance cannot be instantiated.");
    }
}

public static boolean isUpperCaseInEnglish(char c) {
     return (c >= 'A' && c <= 'Z');
}
}