package com.sorald;
public class C360271 {
    long x = 20;

    public static void main(String[] args) {
        // Remove this "Long" constructor (CODE_SMELL, major)
        char[] array = new char[new Long(x).intValue()];
        // Now you can use the array as needed
    }
}