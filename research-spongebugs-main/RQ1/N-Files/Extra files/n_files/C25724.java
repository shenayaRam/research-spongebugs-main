package com.sorald;
public class C25724{
   public String reverseString(String str){
       String reverse="";

       for(int i=str.length()-1; i>=0; i--){

           reverse = reverse + str.charAt(i);

       }
          return reverse;

   }

}
