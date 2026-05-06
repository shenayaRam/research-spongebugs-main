package com.sorald;
public class C377634{
  public static int isPrime(long n)
  {
    if (n<2)
      return 0;
    int flag=1;
    for(int i=2;(i*i)<=n;i++)
    {
      if(n%i==0)
      {
        flag=0;
        break;
      }
      else
        flag=1;
    }

    return flag;
  }

}
