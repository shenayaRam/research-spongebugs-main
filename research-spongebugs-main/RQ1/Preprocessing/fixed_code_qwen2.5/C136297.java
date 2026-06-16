package com.sorald;
import java.util.ArrayList;
import java.util.List;

public class C136297 {
    public void method(String... args) {
        for (String name : args) {
            doSomething();
        }
    }

    // This unused "name" local variable is not used.
}