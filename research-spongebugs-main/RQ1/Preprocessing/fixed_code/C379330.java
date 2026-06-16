package com.sorald;

// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
private C379330() {
    // Code that should not be executed
}

public class C379330 {
    public static boolean flag = false;

    public static void test(boolean b) {
        flag = !b;
    }
}