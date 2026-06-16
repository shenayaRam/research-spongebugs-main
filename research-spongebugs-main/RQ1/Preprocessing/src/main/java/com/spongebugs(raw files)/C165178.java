package com.sorald;
public class C165178{
 int factorial ( int input )
 {
    int x, fact = 1;
     for ( x = input; x > 1; x--) // iterating from n -> n-1 -> n-2 ... 1
      {
         fact *= x;              // multiplying each number into the fact variable to get the factorial
       }
      return fact;
  }

}
