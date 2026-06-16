package com.sorald;
public class C147122{
int solution(int A[], int N) {
    // write your code in C90
    int p,q;
    // forward and backwards iterators
    int fi,bi=N-1;
    // track largest difference
    int diff=0;

    // interate through entire loop
    for(; bi >= 0; --bi){
       // Initialization
       p=q=bi;
       fi=0;

       // looking from the front
       for(fi=0; fi<bi; fi++){
          if(A[fi] <= A[p] && A[q] >= A[fi] && fi<bi){
             p=fi;
             break;
          }
       }
       if(diff < (q-p)){
          diff = (q-p);
       }

       if(diff >= bi){
          break;
       }
    }
    return diff;
}

}
