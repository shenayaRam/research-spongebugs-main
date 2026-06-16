package com.sorald;

import java.lang.String;

/**
 * A class to encapsulate a simple variable.
 */
public class C338584 {
    // Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
    private String initial = "initial";

    // Define a public method to get the initial value
    public static final java.lang.String getInitial() {
        return initial;
    }
}