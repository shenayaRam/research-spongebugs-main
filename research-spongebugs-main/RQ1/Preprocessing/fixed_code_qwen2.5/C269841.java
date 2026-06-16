package com.sorald;

import java.util.Arrays;

public class C269841 {
    public static String invert(String input) {
        StringBuilder sb = new StringBuilder();
        
        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) == '0') {
                sb.append("1");
            } else {
                sb.append("0");
            }
        }
        
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(invert("101"));
        System.out.println(invert("010"));
    }
}