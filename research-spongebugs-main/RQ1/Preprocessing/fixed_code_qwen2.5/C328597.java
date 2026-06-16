package com.sorald;
public class C328597 {
    // Private constructor to hide the implicit public one
    private C328597() {
        // No implementation required for this class
    }

    public static Boolean isValid(String s) {
        s = s.replaceAll("\\s", "");
        if (s.isEmpty()) {
            return false;
        } 
        else {
            return true;
        }
    }
}