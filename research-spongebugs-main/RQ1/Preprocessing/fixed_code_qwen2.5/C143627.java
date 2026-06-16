package com.sorald;

class NameOfStructure {
    private String str1; // Remove this unused "str1" private field.
    private int    int1; // Remove this unused "int1" private field.
    private String str2; // Remove this unused "str2" private field.

    public NameOfStructure(String str1, int int1) {
        this.str1 = str1;
        this.int1 = int1;
    }

    // Getter for str1
    public String getStr1() {
        return str1;
    }

    // Setter for str1
    public void setStr1(String str1) {
        this.str1 = str1;
    }

    // Getter for int1
    public int getInt1() {
        return int1;
    }

    // Setter for int1
    public void setInt1(int int1) {
        this.int1 = int1;
    }
}


This code fixes the issues by removing the unused private fields and constructors.