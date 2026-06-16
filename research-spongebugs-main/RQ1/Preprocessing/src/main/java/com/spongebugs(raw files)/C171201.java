package com.sorald;
public class C171201{
public static String word(int num, String words)
{
  String wordsArr[] = words.split(" ");

  if(num <= 0 || num > wordsArr.length) return null;

  return (wordsArr[num-1]);

}

}
