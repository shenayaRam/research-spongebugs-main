package com.sorald;
public class C91967{
public static String capAllFirstLetters (String s) {
  StringBuilder capped = new StringBuilder("");
  char prev = ' ';
  for (char c : s.toCharArray()) {
    capped.append("" + (Character.isWhitespace(prev) ? Character.toUpperCase(c) : c));
    prev = c;
  } 
  return capped.toString();
}

}
