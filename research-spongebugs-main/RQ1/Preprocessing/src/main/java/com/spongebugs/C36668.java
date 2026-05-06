package com.sorald;
public class C36668{
public static int sumN(int[] A, int n) {
    if (n <= 0)
        return 0;
    return A[n-1] + sumN(A, n-1);
}

}
