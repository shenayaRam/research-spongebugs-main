package com.sorald;
public class C398188{
// Prints all the equilibrium points
public int solutionEquilibrium(int[] A) {
    if( A.length == 0 ) {
        return -1;
    }

    long leftSumAtp[] = new long[A.length];
    long rightSumAtp[]  = new long[A.length];

    leftSumAtp[0] = A[0];
    rightSumAtp[A.length-1] = A[A.length-1];
    for( int i = 1 ; i < A.length ; i++ ) {
        leftSumAtp[i] = leftSumAtp[i-1] + A[i];
        rightSumAtp[A.length-i -1] = rightSumAtp[A.length-i] + A[A.length-i -1];  
    }

    for( int i = 0 ; i < A.length ; i++ ) {
        if( leftSumAtp[i] == rightSumAtp[i] ) {
            System.out.println(i);
        }
    }

    return -1;
}

}
