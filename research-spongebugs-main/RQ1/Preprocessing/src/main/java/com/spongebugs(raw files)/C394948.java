package com.sorald;
public class C394948{
public int solution(int[] A) {

    int countZro = 0;
    int countCars = 0;

    for(int i=0; i<A.length;i++)
    {
        if(A[i] == 0)
        {
            countZro++;
        }

        if(countZro > 0 && A[i]==1 )
        {
            countCars += countZro;

        }

         if(countCars>1000000000)
         {
             return -1;
         }
    }

    return countCars;

}

}
