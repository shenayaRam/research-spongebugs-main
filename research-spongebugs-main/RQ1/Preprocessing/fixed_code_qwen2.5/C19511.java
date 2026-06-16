package com.sorald;

import java.util.*;

class C19511 {
    // <start issue>
    private static final int sharedAttribute = 0; // Remove this unused "sharedAttribute" private field.
    // <end issue>

    // <start issue>
    public void someMethod() {
        System.out.println("Hello, World!"); // Remove this unused print statement.
        // <end issue>

        int sharedVariable = 1; // Remove this unused variable.
        // <end issue>

        // <start issue>
        // <end issue>

        // <start issue>
        // <end issue>
    }
}