package com.sorald;
public class VariableScope {
    int scopedVar = 10; // First declaration
    public static void main(String[] args) {
            int scopedVar = 200; // Second declaration. 
                                 // This is perfectly valid. But it overrides the first declaration.

    }
}

