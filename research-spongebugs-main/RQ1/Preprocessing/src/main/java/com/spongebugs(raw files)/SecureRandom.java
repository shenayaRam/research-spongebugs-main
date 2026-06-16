package com.sorald;
public class SecureRandom {

   public static void main(String[] args) {
      java.security.SecureRandom randomNumbers = new java.security.SecureRandom();
      for (int count = 1; count <=20; count++) {
         int face = 1+randomNumbers.nextInt(6);
         System.out.printf( " %d" , face);
         if (count %5 ==0) {
            System.out.println();
         }
      }
   }

}

