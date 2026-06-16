package com.sorald;
public class C184352{
public String starOut(String str)
{
  boolean lastIsStar = false;
  String result = "";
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
           result = result.substring(0, result.length()-1);
        }
     }
     else
     {
        result += c;
        lastIsStar = false;
     }
  }
  return result;
}

}
