package com.sorald;
public class C173948{
  private C173948() {}

  public static String reve(String sentence) {
    char[] characters = sentence.toCharArray();
    int i = 0;
    int j = sentence.length()-1;

    while(j > i) {
      char temp = characters[i];
      characters[i] = characters[j];
      characters[j] = temp;
      i++;j--;
    }

    return new String(characters);
  }
}