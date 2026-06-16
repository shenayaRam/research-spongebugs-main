package com.sorald;
public class C23372{
public void interleaveVariableLengthArrays(Object[] a, Object[] b){
   int maxLen = Math.max(a.length, b.length);
   for(int i = 0; i < maxLen; i++){
      if(a.length > i){
         System.out.print(a[i]);
      }
      if(b.length > i){
         System.out.print(b[i]);
      }
   }
}

}
