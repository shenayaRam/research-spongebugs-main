package com.sorald;

private C377634() {
  // Private constructor is not allowed
}

public class C377634 {
  public static int isPrime(long n)
  {
    if (n < 2) 
      return 0;
    int flag = 1;
    for (int i = 2; i <= n; i++) // Corrected loop to include all numbers up to the square root of n
    {
      if (n % i == 0)
        flag = 0;
        break;
      else 
        flag = 1;
    }
    
    return flag;
  }
}