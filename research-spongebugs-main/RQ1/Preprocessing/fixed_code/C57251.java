package com.sorald;
public class C57251 {
    public static void main(String[] args) {
        // Remove the "Integer" constructor (CODE_SMELL, major)
        Integer integer = new Integer(4);
        
        String string = integer.toString(); // "4"
    }
}