package com.sorald;
public class C331304{
private static void swap(int[] arr, int i, int j) {
    if (i == j) {
        return;
    }
    int temp = arr[i];
    arr[i] = arr[j];
    arr[j] = temp;
}

private static void swap(double[] arr, int i, int j) {
    if (i == j) {
        return;
    }
    double temp = arr[i];
    arr[i] = arr[j];
    arr[j] = temp;
}

}
