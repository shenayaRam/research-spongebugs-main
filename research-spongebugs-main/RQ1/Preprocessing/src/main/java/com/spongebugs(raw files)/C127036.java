package com.sorald;
public class C127036{
int[] reverse(int[] a) {
    int len = a.length;
    int[] result = new int[len];
    for (int i = len; i > 0 ; i--)
        result[len-i] = a[i-1];
    return result;
}

}
