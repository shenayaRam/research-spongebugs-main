package com.sorald;

// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C3426 {
    public static boolean checkSomething(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                if (arr[i] <= arr[j] - 10) return false;
            }
        }

        return true;
    }
}