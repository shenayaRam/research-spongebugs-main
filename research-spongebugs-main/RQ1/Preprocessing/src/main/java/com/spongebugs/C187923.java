package com.sorald;
public class C187923{
public static void main(String args[])
{
    int arr[] = { 1, 2, 3, 4, 5, 6 };
    fun(arr, 2, 5);
}

public static void fun(int a[], int m, int n)
{
    for (int i = m; i < n; i++) {
        System.out.printf("%d ", a[i]);
    }
}

}
