package com.sorald;

public class C245285 {
    public static String groupDigits(int amount) {  
        StringBuilder total = new StringBuilder();

        while (amount > 0) {
            Integer digits = amount % 1000;
            amount = amount / 1000;
            total.append(digits).append(" "); // Use a StringBuilder for better string concatenation
        }

        return total.toString();
    }
}