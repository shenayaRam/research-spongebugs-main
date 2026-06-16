package com.sorald;

private C298841() {}

public class C298841 {
  // <end issue>

  public static int min(int x, int y, int z) {
    int Min =  (y > x) ? x : y;
    return Min;
  }

  public static int max(int x, int y, int z) {
    int Max =  (y > x) ? y : x;
    return Max;
  }

  public static int average(int x, int y, int z) {
    return (x + y + z) / 3;
  }
}