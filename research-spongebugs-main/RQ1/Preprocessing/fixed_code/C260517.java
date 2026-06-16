package com.sorald;

public class C260517 {
    public static void main(String[] args) {
        double x = Double.parseDouble("1.574e10");
        // <end issue>
        
        String s = String.format("%.2f", x);
    }
}