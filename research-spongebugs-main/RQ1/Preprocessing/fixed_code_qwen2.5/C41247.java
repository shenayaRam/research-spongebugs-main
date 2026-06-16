package com.sorald;
import java.util.Arrays;

public class C41247 {
    private C41247() { }

    static String[] tens = {" ", " ", "twenty", "thirty", "fourty", "fifty", "sixty", "seventy", "eighty", "ninety"};

    public static void main(String[] args) {
        for (int i = 0; i < 12; i++) {
            System.out.println(tens[i]);
        }
    }
}