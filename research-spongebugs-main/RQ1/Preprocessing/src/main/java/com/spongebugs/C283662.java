package com.sorald;
public class C283662{
public static void main(String[] args) {
    int[] arr = { 0, 0, 0, 0, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 5, 5, 5, 5, 8,
            8, 10, 10, 2, 2, 2, 3, 3, 7, 7 };
    int v = arr[0];
    System.out.print(v);
    for (int i = 1; i < arr.length; i++) {
        if (arr[i] != v) {
            v = arr[i];
            System.out.printf(", %d", v);
        }
    }
    System.out.println();
}

}
