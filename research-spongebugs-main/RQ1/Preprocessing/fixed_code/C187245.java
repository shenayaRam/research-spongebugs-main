package com.sorald;
import java.util.*;

class C187245{
 public static String formattedString(char[] c, int len1, char[] d, int len2, char[] e, int len3) {
  int i = 0;

 // Use a StringBuilder instead.
  StringBuilder sb = new StringBuilder();

  for (char a : c) {
      // Use a StringBuilder instead.
      sb.append(a);
  }

  for (char a : d) {
      // Use a StringBuilder instead.
      sb.append(a);
  }

  for (char a : e) {
      // Use a StringBuilder instead.
      sb.append(a);
  }

  return sb.toString();
 }
}