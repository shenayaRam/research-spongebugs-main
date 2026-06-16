package com.sorald;
public class C330978 {
    private String str;

    public C330978(String str) {
        this.str = str;
    }

    private static void printStrings(String str, int num) {
        for (int i = 0; i < num; i++) {
            System.out.print(str + (i == num - 1 ? "" : " "));
        }
    }
}