package com.sorald;
public class C245104{
  public static String season(int month, int day)
  {
    if(month <= 3 && day <= 15)
    {
        return "winter";
    }
    else if(month <= 6 && day <= 15)
    {
        return "spring";
    }
    else if(month <= 9 && day <= 15)
    {
        return "summer";
    }
    else
    {
        return "fall";
    }
  }

}
