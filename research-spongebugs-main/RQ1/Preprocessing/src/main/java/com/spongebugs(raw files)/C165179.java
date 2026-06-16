package com.sorald;
public class C165179{
 public int Factorial(int n)
   {
    if (n == 0) 
         {
        return 1; //Base condition - If factorial reaches 0 return 1 and end recursion
          }
    else
            {
        return n * Factorial(n-1); // For factorial of n, function returns n * Factorial(n-1) i.e recursively calling  the factorial function with one less value in the parameter untill 0 is reached (upon which base condtiion will be evaluated)
             }
     }

}
