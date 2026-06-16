package com.sorald;

public class C360800 {
    // Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
    private C360800() {
        // Implementation of the private constructor
    }

    public static double percent90OrMore(int[] temp) {
        int count = 0;
        for (int i = 0; i < temp.length; i++) {
            if (temp[i] >= 90) {
                count++;
            }
        }   
        return (double)count / temp.length;
    }
}