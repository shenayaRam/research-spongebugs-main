package com.sorald;
public class C77480{
 //print the numbers from the array

public static void printArray()
{
  for(int i = 1; i <= 25; i++){
      if(i % 5 == 0){
          System.out.print(i);
          System.out.println();
      }
      else{
          System.out.print(i + ",");
      }
  }

}

}
