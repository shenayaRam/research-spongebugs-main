package com.sorald;
public class C263264{
public static void main(String[] args) {
    int[] h = {1, 2, 3, 4, 5};
    int[] v = {1, 2, 3, 4, 5};
    for (int i = 0; i < h.length; i++) {
        for (int j = 0; j < v.length; j++) {
            System.out.printf("%5d", h[i] * v[j]);
        }
        System.out.println();
    }
}

}
