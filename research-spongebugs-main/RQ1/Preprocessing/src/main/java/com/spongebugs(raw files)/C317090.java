package com.sorald;
import java.util.Date; // 1

class FoobarTimeMachine {
  public static void main(String[] args) {
    Date date; // 2
    for(long i = 1000l; i <= 100000000000l; i *= 10) { // 3
      System.out.println("Time elapsed since epoch: " + i + " milliseconds");
      date = new Date(i); // 4
      System.out.println("Corresponding date: " + date); // 5
    }
  }
}

