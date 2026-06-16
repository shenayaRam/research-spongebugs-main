package com.sorald;
public class C395572{
public int maxBlock(String str) {

    int max = 0;

    for(int i = 0 ; i < str.length() ; i ++ ) {
       char compareChar = str.charAt(i);
       int count = 0;
       while (i + 1 < str.length() 
              && compareChar == str.charAt(i+1)) {
           i++;
           count ++;
      } 

      if (max < count + 1) {
         max = count + 1;
      }
   }
   return max;

}

}
