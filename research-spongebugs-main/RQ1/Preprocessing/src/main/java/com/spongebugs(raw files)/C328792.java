 package com.sorald; class ArraysInMethods {  
     public static void main(String[] args) {  
         int array[]={1,6,2,5,3,8,9,0,5};  
         Add5(array);  
         for(int y : array){  
             System.out.println(y);  
         }   
     }  
     public static void Add5(int x[]){  
         for(int counter=0; counter < x.length; counter++){  

             x[counter]+=5;
         }
      }
 }

