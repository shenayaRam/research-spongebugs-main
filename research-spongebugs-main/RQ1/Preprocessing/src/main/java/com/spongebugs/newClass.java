package com.sorald;
 public class newClass{
      public static void main(String[] args){
           int X = 5;
           for(int i = 0; i < 10; i++){
               long s = System.nanoTime();
               while( (System.nanoTime() - s) / 1000000000 < X);
               System.out.println("Hello");
           }
      }
 }

