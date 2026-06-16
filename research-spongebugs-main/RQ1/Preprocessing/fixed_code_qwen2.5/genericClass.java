package com.sorald;

import java.util.ArrayList;
import java.util.List;

public class GenericClass {
    void foo() {
        Object t = new Object(); // Not allowed
        // Add an ArrayList to store objects of type T
        List<Object> list = new ArrayList<>();
        list.add(t);
        // Continue with code that uses the list
    }
}