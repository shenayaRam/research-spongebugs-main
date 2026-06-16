package com.sorald;
public class C36672{
static int sumN(int[] A, int n) {
    if (n < 0 || n > A.length - 1) return 0; // or some error value
    if (n == 0) return A[0]; // so not n
    return sumN(A, (n-1)) + A[n];
}

}
