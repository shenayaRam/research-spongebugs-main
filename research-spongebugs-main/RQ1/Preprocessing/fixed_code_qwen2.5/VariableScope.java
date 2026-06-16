package com.sorald;

public class VariableScope {
    public static void main(String[] args) {
        int scopedVar = 10; // First declaration
        int scopedVar = 200; // Second declaration.
    }
}


In the provided code, the second declaration of `scopedVar` is redundant and will cause a `Minor Code Smell`. This issue can be corrected by removing this line.