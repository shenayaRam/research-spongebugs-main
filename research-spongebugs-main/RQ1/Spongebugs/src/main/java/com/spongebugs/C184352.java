package com.sorald;
public class C184352{
public String starOut(String str)
{
  boolean lastIsStar = false;
  StringBuilder result = new StringBuilder("");
  for(int i = 0; i < str.length(); i++)
  {
     char c = str.charAt(i);
     if(lastIsStar)
     {
        if(c != '*')
        {
            lastIsStar = false;
        }
     }
     else if(c == '*')
     {
        lastIsStar = true;
        if(i-1 > -1)
        {
           result = new StringBuilder(result.substring(0, result.length()-1));
        }
     }
     else
     {
        result.append(c);
        lastIsStar = false;
     }
  }
  return result.toString();
}

}
