package com.sorald;

public class C208244 {
    // <end issue>
    private static int[] widthes = {9, 99, 999, 9999, 99999};
    private static int numberWidth(int v) {
        for (int i = 0; i < widthes.length; i++) {
            if(widthes[i] > v) return (i + 1);
        }
        return -1;
    }
    private static void printArray(int v) {
        int width = 8;
        int numberWidth = numberWidth(v);
        int left = (width - numberWidth) / 2;
        int right = width - numberWidth - left;
        for (int i = 0; i < left; i++) {
            System.out.print(" ");
        }
        System.out.print(v);
        for (int i = 0; i < right; i++) {
            System.out.print(" ");
        }
    }
}