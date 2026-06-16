package com.sorald;
// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
private C320603() {
    // Private constructor can be used only in this class and its subclasses
}

public class C320603 {
    static final int num = 5;

    // Existing code here
}