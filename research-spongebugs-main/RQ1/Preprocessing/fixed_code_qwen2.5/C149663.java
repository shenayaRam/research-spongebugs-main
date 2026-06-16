package com.sorald;

public class C149663 {
  // <end issue>
  public static int countMatches(int[] array, int match) throws Exception {
    int count = 0;
    
    for (int i = 0; i < array.length; i++) {
      if (array[i] == match) count++;
    }
    
    return count;
  }
}