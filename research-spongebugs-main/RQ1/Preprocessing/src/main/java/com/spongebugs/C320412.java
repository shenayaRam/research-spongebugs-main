package com.sorald;
public class C320412{
public static boolean allPositive(int... numbers)
{
  for(int number : numbers)
  {
    if(number < 0)
      return false;
  }

  return true;
}

}
