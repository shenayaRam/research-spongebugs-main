package com.sorald;
public class C49951{
public String truncate(String str, String tail) {
  int lengthOfTail = tail.length();
  int indexOfTail = str.indexOf(tail);
  return str.substring(0, indexOfTail + lengthOfTail);
}

}
