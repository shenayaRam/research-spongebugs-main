package com.sorald;
public class C347541{
public static void reverse(int[] list) {
    for (int i = 0; i < list.length / 2; i++) {
        int t = list[(list.length - 1) - i];
        list[(list.length - 1) - i] = list[i];
        list[i] = t;
    }
}

}
