package com.sorald;

// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
private C347434() {}

public class C347434{
    public static boolean isOdd(int num) {
        return ((num % 2) == 1);
    }

    public static boolean isEven(int num) {
        return !isOdd(num);
    }
}