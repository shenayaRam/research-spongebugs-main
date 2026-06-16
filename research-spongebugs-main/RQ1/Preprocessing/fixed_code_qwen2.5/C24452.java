package com.sorald;

import java.util.Arrays;
import java.util.StringBuilder;

public class C24452 {
    public String convertBinaryArrayToString(String binary[]) {
        StringBuilder result = new StringBuilder();
        for (String i : binary) {
            result.append((char) Byte.parseByte(i, 2));
// <end issue>
        }
        return result.toString();
    }

    public static void main(String[] args) {
        String[] binaryArray = {"110", "011", "100"};
        System.out.println(convertBinaryArrayToString(binaryArray)); // Should print "hello"
    }
}