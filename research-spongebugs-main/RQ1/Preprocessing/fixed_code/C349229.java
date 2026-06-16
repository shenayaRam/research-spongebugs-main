package com.sorald;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class C349229 {
    public static void main(String[] args) {
        // Remove this "String" constructor (CODE_SMELL, major)
        String s = new String("Test");
        
        // Add some list operations here
        List<String> numbers = Collections.emptyList();
        List<String> names = new ArrayList<>();
        
        // Example: adding elements to lists
        numbers.add("One");
        names.add("Two");
        names.add("Three");
    }
}