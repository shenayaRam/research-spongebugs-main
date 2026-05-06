package com.sorald;
public class C92860{
public static int power(int base, int power){

     if (power == 0)

          return 1;

     else

          return base * power(base, power-1);

}

}
