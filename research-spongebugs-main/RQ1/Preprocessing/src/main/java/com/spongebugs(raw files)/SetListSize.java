package com.sorald;
   import  java.util.Scanner;

public class SetListSize  {
   private static int [] listA;

   public static final void main(String[] igno_red)  {
      SetListSize.setListSize();
      for(int i : listA)  {
         System.out.println(i);
      }
   }

   public static void setListSize () {

       Scanner reader = new Scanner (System.in);

       while (true) {
           System.out.print("Enter array size for between [1-50]: ");
           int listSize = Integer.parseInt(reader.nextLine());

           if (listSize > 50 || listSize < 1) {

               System.out.println("Array size must be between [1-50]");

           } else {
               //Reference the array statically
               SetListSize.listA = new int [listSize];
               break;
           }
       }
   }
}

