package com.sorald;
public class C42241{
public static boolean hasBAB(String str) {
  if (str.length() < 3) return false;
  if ("bab".equals(str.substring(0,3)))
    return true;
  else
    return hasBAB(str.substring(1));
}

}
