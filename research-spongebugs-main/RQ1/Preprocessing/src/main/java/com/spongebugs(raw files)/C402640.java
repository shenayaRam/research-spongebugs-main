package com.sorald;
public class C402640{
private static int solution(int[] a) {
    // TODO Auto-generated method stub

    int sum=0;
    int absSum=0;
    int minAbsSlice=10000;

    for(int i=0;i<a.length;i++){
        sum=a[i];
        for(int j=1;j<a.length;j++){
            if(j>=i){
                absSum=sum+a[j];
                if(absSum<sum){
                    sum=absSum;
                    absSum=Math.abs(absSum);

                }else{

                    absSum=Math.abs(sum);
                    sum=absSum;
                }
            }
        }
        sum=0;
        if(minAbsSlice<absSum){
            minAbsSlice=minAbsSlice;
        }else{
            minAbsSlice=absSum;
        }

    }
    return minAbsSlice;
}

}
