package com.sorald;
public class Juice 
{
  public static void main(String[] args) 
  {
      //sets up the array
      int[] numbers = {1,2,3,4,5,6,7,8,9,10,12,11,13,14,15,16,17,18,19,20,21,22,23,24,25,26,27,28,29,30,31,32};

      //title
      System.out.println("Printing Array: ");

      //counting the elements
      for (int i = 0; i < numbers.length; i++)
          {
              //prints each element value with 4 spaces in between
              System.out.printf("%4d", numbers[i]);

              //once line reaches ten values; print new line
              if (i % 10 == 9)
              {
                System.out.printf("\n");
              }
          }
   }
}

