package com.sorald;
public class C339865{
public static void main(String[] argv)
  {
    String str = "a:FirstElement/aa:SecondElement/aaa:ThirdElement";

    String[] splits = str.split("/?[a-z]*:");

    String finalStr = "";
    for (String s : splits)
    {
      if (!finalStr.isEmpty())
      {
        finalStr += "/";
      }
      finalStr += s;
    }

    System.out.println(finalStr);
  }

}
