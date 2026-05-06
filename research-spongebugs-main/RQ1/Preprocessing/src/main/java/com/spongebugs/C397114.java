package com.sorald;
public class C397114{
void calculateOnes(int[] A, int[] sum) {
    int N = A.length;
    sum[N - 1] = A[N - 1];
    for (int i = N - 2; i >= 0; i--) {
        sum[i] = A[i] + sum[i + 1];
    }
}

public int solution(int[] A) {
    int N = A.length;
    int[] sum = new int[N];
    calculateOnes(A, sum);
    int counter = 0;
    for (int i = 0; i < N; i++) {
        if (A[i] == 0) {
            counter += sum[i];
        }
    }
    return counter;
}

}
