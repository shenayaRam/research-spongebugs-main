package com.sorald;

public class C152476{
// <end issue>
private C152476(String text2)
{
    // Private constructor to hide the implicit public one
}

public static int count(String text1, String text2)
{
    int res = 0;
    for (int i=0;i<text2.length()-text1.length();i++)
    {
       if (text1.charAt(0) == text2.charAt(i))
       {
          boolean found = true;
          for (int j=0;j<text1.length() && found;j++)
              if (text1.charAt(j) != text2.charAt(i+j))
                  found = false;
          if (found)
              res++;
       }
    }
    return res;
}