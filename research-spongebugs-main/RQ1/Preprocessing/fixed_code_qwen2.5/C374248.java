package com.sorald;

// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C374248 {
    // Remove this unused "OuterChar" private field. (CODE_SMELL, major)
    private static final char OuterChar = '*';
    // Remove this unused "InnerChar" private field. (CODE_SMELL, major)
    private static final char InnerChar = ' ';
    // Remove this unused "Size" private field. (CODE_SMELL, major)
    private static final int Size = 10;
}