package com.sorald;
// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C915 {
    private int SCREEN_SIZE; // private field
    
    private C915() { // Remove this unused "SCREEN_SIZE" private field.
        SCREEN_SIZE = 300;
    }
}