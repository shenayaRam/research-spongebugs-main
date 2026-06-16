package com.sorald;

// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class SampleClass {

    private static String savedName = "";

    // Corrected: Use a private constructor to hide the implicit public one
    private SampleClass() {}

    public static String getSavedName() {
        return savedName;
    }

    // Corrected: Used a private constructor to hide the implicit public one
    private SampleClass(String name) {
        this.savedName = name;
    }
}