package com.sorald;
public class C91747{
public static char[] checkMethod(char[] checkArray, char[] wordArray, char letter)
{
   boolean flag = false;

   for(int i=0; i<checkArray.length; i++)
   {

      if(wordArray[i] == letter)
      {
          checkArray[i] = letter;
          flag = true;
      }
   }

   if(flag == true)
       System.out.println("Good job!");
   else 
       System.out.println("Aww.. Try again");

   return checkArray;
}

}
