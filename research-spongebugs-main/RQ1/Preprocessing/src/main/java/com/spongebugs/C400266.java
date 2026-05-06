package com.sorald;
public class C400266{
int solution(int A[], int N) {
    // write your code in C99 (gcc 4.8.2)
    int X = 0, count = 0, i;

    for(i = 0; i < N; i++)
    {
        if(A[i] == 0)
          X++;
        else {
            count += X;
        }        

        if(count > 1000000000) {
            return -1;
        }
    }

    return count;
}

}
