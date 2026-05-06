package com.sorald;
public class C70948{
int countOccurrences(String str, String what) {
  int index, n;
  index = n = 0;

  // Increase n as long as there are occurrences after the
  // last found index
  while(index < str.length() && (index = str.indexOf(what, index)) != -1) {
    n++;
    index += what.length();
  }

  return n;
}

}
