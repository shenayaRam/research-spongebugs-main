package com.sorald;
import java.util.*;
import java.io.*;
public class RandomNumberMatch
{
  public static void main(String[] args) throws Exception
  {
     Scanner num = new Scanner (new File ("numbers.dat"));
     Random ran = new Random();
     int x = ran.nextInt(100);
     int number;
     boolean hasNumber = false;
     while(num.hasNext())
     {
        number = num.nextInt();

        if(number == x)
        {
           System.out.println("The number " + x + " is in the file");
           hasNumber = true;
        }    
     }
     if(!hasNumber){
         System.out.println("The number " + x + " is not in the file");
     }
    }
   }

