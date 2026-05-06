package com.sorald;
class TestArrayGen {
   public static int[] createRandomNumber(int characters) {
      int randomNumberArray[] = new int[characters];
      randomNumberArray[0] = (int)(Math.random() * 10);
      for(int i = 1; i < characters; i++) {
         do {
            randomNumberArray[i] = (int)(Math.random() * 10);
         } while(randomNumberArray[i] == randomNumberArray[i-1]);
      }
      return randomNumberArray;
   }

   public static void main(String[] args) {
      for(int number : createRandomNumber(20)) {
         System.out.print(number + " ");
      }
      System.out.println();
   }
}

