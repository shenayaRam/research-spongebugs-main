package com.sorald;
public class C396877{
public boolean solution(int[] A, int[] B, int max) {
    int[] listA = new int[max+1];
    int[] listB = new int[max+1];
    int listAsum =0;
    int listBsum=0;

    for(int i = 0; i<A.length; i++){
        listA[A[i]]++;
        listAsum +=A[i];
        listBsum +=B[i];
    }
    int diff = listAsum - listBsum;
    if(diff%2 == 1) return false;
    diff /=2;
    for(int i=0; i<A.length; i++){
        if((B[i] - diff) >= 0  && (B[i]-diff) <= max && listA[(B[i]-diff)] > 0) return true;
    }
    return false;
}

}
