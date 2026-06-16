package com.sorald;
public class C352295{
public static int[] getPoints(String str) {
    if (str == null) {
        return null;
    }
    char[] chars = str.toCharArray();
    int[] out = new int[chars.length];
    for (int i = 0; i < chars.length; i++) {
        out[i] = chars[i];
    }
    return out;
}

}
