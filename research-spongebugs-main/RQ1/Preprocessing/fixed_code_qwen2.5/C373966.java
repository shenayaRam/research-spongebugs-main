package com.sorald;

public class C373966 {
    private int[] sortInput(String input) {
        input = input.toLowerCase();
        int[] list = new int[26];
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                list[ch - 'a']++;
            }
        }
        return list;
    }
}