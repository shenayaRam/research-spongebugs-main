package com.sorald;

import java.util.Arrays;

public class C336461 {

    public static void twice(int[] a, int[] b, int[] c) {
        // Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
        public C336461() {
            // Your implementation goes here
        }

        // Rest of the code remains unchanged
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 2, 3, 3, 4};
        int[] b = {5, 5, 5, 6, 6, 7};
        int[] c = {8, 8, 8, 9, 9, 10};

        twice(a, b, c);
    }
}