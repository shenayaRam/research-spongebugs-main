package com.sorald;
public class C91967{
public static String capAllFirstLetters (String s) {
  String capped = "";
  char prev = ' ';
  for (char c : s.toCharArray()) {
    capped += "" + (Character.isWhitespace(prev) ? Character.toUpperCase(c) : c);
    prev = c;
  } 
  return capped;
}

}
