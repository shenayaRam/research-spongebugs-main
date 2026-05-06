package com.sorald;
public class C352292{
public static int[] codepoints(String str) {
    int[] arr = new int[str.length()];
    for (int i = 0; i < arr.length; i++) {
        arr[i] = str.charAt(i);
    }
    return arr;
}

}
