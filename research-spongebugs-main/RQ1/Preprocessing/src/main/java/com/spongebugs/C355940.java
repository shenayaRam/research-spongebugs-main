package com.sorald;
public class C355940{
  private static int specialAdd (int a, int b) {
      if(a < 100) {
        return 100 * a + b;
      } else {
        return a + b;
      }
    }
  public static void main(String[] args) {
    System.out.println("" + specialAdd(10,20));
    System.out.println("" + specialAdd(11,21));
    System.out.println("" + specialAdd(12,23));
  }

}
