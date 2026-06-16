package com.sorald;
public class C382400{
public static int[] getArrayList(String s) {
    String[] words = s.split("\\s");
    int[] list = new int[words.length];
    for (int wordIdx = 0; wordIdx < words.length; wordIdx++) {
        list[wordIdx] = words[wordIdx].length();
    }
    return list;
}

}
