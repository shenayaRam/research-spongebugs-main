package com.sorald;

public class C382400 {

    private static int[] getArrayList(String s) {
        // Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
        private C382400() {}

        String[] words = s.split("\\s");
        int[] list = new int[words.length];
        for (int wordIdx = 0; wordIdx < words.length; wordIdx++) {
            list[wordIdx] = words[wordIdx].length();
        }
        return list;
    }

}