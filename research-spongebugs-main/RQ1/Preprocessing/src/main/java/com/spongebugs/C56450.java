package com.sorald;
public class C56450{
public static boolean isPrime(int n)
{
   int root = (int)Math.sqrt(n);
   for (int i = 2; i <= root; i++) {
       if(n % i == 0) {
           return false;
       }
   }
   return true;
}

}
