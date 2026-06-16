package com.sorald;
public class C401194 {
    public String doubleChar(String str) {
        StringBuilder newStr = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char add = str.charAt(i);
            // Use a StringBuilder instead. (CODE_SMELL, minor)
            newStr.append(add).append(add);
        }
        return newStr.toString();
    }
}