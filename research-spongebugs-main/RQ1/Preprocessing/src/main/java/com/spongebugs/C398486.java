package com.sorald;
public class C398486{
public int solution(int[] A) {
    // write your code in Java SE 8
    boolean isZero = false;
    long pairCount = 0;
    int zeroCount = 0;
    long LIMIT_CAR_COUNT = 1000000000;
    for (int i = 0; i < A.length; i++) {
        if (A[i] == 0) {
            isZero = true;
            zeroCount++;
        }
        if (A[i] == 1 && isZero)
            pairCount = pairCount + zeroCount;
    }
    if (pairCount > LIMIT_CAR_COUNT)
        return -1;
    else
        return (int) pairCount;
}

}
