package com.sorald;
public class C91747{

    private char[] checkArray;

    public C91747(char[] checkArray) {
        this.checkArray = new char[checkArray.length];
        System.arraycopy(checkArray, 0, this.checkArray, 0, checkArray.length);
    }

    public static char[] checkMethod(char[] checkArray, char[] wordArray, char letter) {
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