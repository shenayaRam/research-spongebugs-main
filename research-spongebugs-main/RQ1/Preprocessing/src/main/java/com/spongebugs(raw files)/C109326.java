package com.sorald;
public class C109326{
private int[] getDuplicates(String string) {
  String str = string.toLowerCase();
  int[] charCounts = new int[27];
  for (int i = 0; i < str.length(); i++) {
    char c = str.charAt(i);
    if (c == ' ') {
      charCounts[26]++;
    }
    else {
      charCounts[c - 'a']++;
    }
  }

  return charCounts;
}

}
