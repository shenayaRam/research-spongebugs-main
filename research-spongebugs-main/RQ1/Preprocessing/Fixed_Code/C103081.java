package com.sorald;

class Sekar {
  private static final int I = 900;
  private static final int J = 100;

  static void max() {
    final int k;
    if (I > J) {
      k = I;
    } else {
      k = J;
    }
    System.out.println("The maxmimum vale between" + I + "and" + J + "is :" + k);
  }

  public static void main(String[] args) {
    max();
  }
}