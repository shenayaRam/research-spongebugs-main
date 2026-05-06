package com.sorald;
public class shifter {
      public int[] shiftLeft(int[] a){
          int[] b = a;
          if(a.length>1){
             int i = 0;
              while(i < a.length-1){
                    int x = b[i];
                    b[i] = b[i+1];
                    b[i+1] = x;
                    i++;
                }
             return b;   
         }
         else return a;
     }

     public static void main(String[] args) {
         shifter A = new shifter(); 
         int[] a = {6,2,3,4,7,8};//change this
         A.shiftLeft(a);
         for(int i =0 ;i<a.length;i++){//print it
         System.out.println(a[i]);
         }
     }
 }

