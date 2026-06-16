package com.sorald;
// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
private C390735() {
    // Code implementation goes here
}

public class C390735 {
    public static int add(int x) {
        return x == 0 ? 0 : (x + add(x-1));
    }
}