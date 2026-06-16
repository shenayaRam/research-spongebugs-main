package com.sorald;
public class C169113{
public static int solve (String[] strings, char target) {
  int count = 0;

  for (String s : strings) {
    for (int i = 0; i < s.length(); i++) {
      if (target == s.charAt(i)) {
        count++;
      }
    }
  }

  return count;
}

}
