package com.sorald;
public class C395573{
public int solution(int[] A) {
        // write your code in Java SE 8
         int output = 0;
      int noOfZero = 0;
      for (int i = 0; i < A.length; i++) {
         if (A[i] == 0) {
            noOfZero += 1;
            continue;
         }
         if (A[i] == 1 && noOfZero > 0) {
            output += noOfZero * A[i];
         }
      }
      if(output > 1000000000 || output < 0){
         return -1;
      }

      return output;
    }

}
