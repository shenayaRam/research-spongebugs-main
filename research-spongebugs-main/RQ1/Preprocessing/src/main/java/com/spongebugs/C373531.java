package com.sorald;
public class C373531{
public static int getDistance(int[] arr, int d, int s) {
       int indexD = -1; int indexS = -1;

       for (int i=0; i< arr.length; i++) {
           if (arr[i] == d) indexD = i;
           else if (arr[i] == s) indexS = i;

           if (indexD != -1 && indexS != -1)
               break;
       }
       if (indexD == -1 || indexS == -1) return -1;
       return Math.abs(indexD - indexS);
}

}
