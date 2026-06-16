package com.sorald;
public class C34460 {
    // Remove this "Integer" constructor (CODE_SMELL, major)
    public C34460() {
        // Initialize a default instance of Integer
        this(5);
    }
}