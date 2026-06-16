package com.sorald;

public class C203594 {
  private static int countOccur(char[] arr, int st, int end) {
    final char ch = arr[st]; // 'st' is start. 
    int count = 1;
    for (; count < end - st; count++) { // <-- don't exceed the array boundary
      if (ch != arr[st + count]) { // <-- break if not the same character
        break;
      }
    }
    return count; // <-- return the count
  }
}