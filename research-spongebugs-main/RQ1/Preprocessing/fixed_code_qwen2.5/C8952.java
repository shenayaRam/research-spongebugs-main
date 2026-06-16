package com.sorald;
public class C8952 {
// Remove the "new String" constructor (CODE_SMELL, major)
    String name;

    public C8952() {
        // Remove this default constructor (CODE_SMELL, major)
        name = "";
    }
}