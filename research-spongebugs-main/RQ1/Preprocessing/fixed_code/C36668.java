package com.sorald;
public class C36668{
private int[] A;
private int n;

public C36668(int[] A, int n){
    this.A = A;
    this.n = n;
}

public static int sumN(int[] A, int n) {
    if (n <= 0)
        return 0;
    return A[n-1] + sumN(A, n-1);
}