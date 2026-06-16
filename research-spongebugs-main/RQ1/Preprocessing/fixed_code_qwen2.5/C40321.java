package com.sorald;
public class C40321 {
    public void xyz(String parameter) {
        // Complicated logic that might span 20-30 lines.

        // Use a local variable to store the value of parameter before modifying it.
        String temp = parameter;

        // Remove this useless assignment to local variable "parameter". (CODE_SMELL, major)
        parameter = "Joe";

        // More complicated logic that might span a few lines.

        // New logic being added that needs reference to the value of the parameter.
    }
}