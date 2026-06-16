package com.sorald;
import java.io.*;

public class Armstrong
{
  public static void main(String args[]) throws IOException
  {
    InputStreamReader read = new InputStreamReader(System.in);
    BufferedReader    in   = new BufferedReader(read);
    int modifiedNumber, originalNumber, modifiedNumberWithUnitsDigitZero, 
        unitsDigit, runningSum; 

    System.out.println("Enter your number:");
    modifiedNumber = Integer.parseInt(in.readLine()); 

    runningSum = 0;
    originalNumber = modifiedNumber;

    while(modifiedNumber > 0)
    {
      modifiedNumberWithUnitsDigitZero = modifiedNumber / 10 * 10;
      unitsDigit     = modifiedNumber - modifiedNumberWithUnitsDigitZero;
      runningSum    += unitsDigit * unitsDigit * unitsDigit;
      modifiedNumber = modifiedNumber / 10;
    }

    System.out.println("The number " + originalNumber 
      + (originalNumber == runningSum ? " IS" : " is NOT") 
      + " an Armstrong number because sum of cubes of digits is " + runningSum);
  }
}

