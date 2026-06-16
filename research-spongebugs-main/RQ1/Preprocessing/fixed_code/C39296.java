package com.sorald;
public class C39296{

   public static String reverse1(int number){
      if (number == 1){
         return "1";
      } else {
         return number + ", " + reverse1(number - 1);
      }
   }

   private C39296() { // Fix the constructor to make it private
      // Add your code here
   }
}