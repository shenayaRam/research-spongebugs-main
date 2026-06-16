package com.sorald;
public class C281638{
  public static int closestNumber(int num) {
    for (int i = num + 1; i < Integer.MAX_VALUE; i++) {
      if (containsOnly(i,4,7)) {
        return i;
      }
    }
    throw new RuntimeException("Your number was too close to Integer's max value!");
  }

  public static boolean containsOnly(int evaluate, int numeralA, int numeralB) {
    while (evaluate > 0) {
      int digit = evaluate % 10;
      if (digit != numeralA && digit != numeralB) return false;
      evaluate = evaluate / 10;
    }
    return true;
  }

}
