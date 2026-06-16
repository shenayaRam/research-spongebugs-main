package com.sorald;
public class C326904{
public static int[] convert(String str) {
    int[] result = new int[str.length()];
    for (int i = 0; i < str.length(); i++) {
        result[i] = str.charAt(i);
    }
    return result;
}

}
