package com.sorald;
public class C144019 {
    private C144019() { // <end issue>
        throw new UnsupportedOperationException("Cannot be instantiated");
    }
    
    public static String padRight(String s, int n) {
        return String.format("%1$-" + n + "s", s);  
    }
    
    public static String padLeft(String s, int n) {
        return String.format("%1$" + n + "s", s);  
    }
}