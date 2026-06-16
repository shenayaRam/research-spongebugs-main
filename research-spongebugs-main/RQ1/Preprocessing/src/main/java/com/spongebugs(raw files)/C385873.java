package com.sorald;
public class C385873{
   public int solution(int[] A) {

    if (A.length == 1) {
      return 0;
    }

    long westCars = 0;
    for (int i : A) {
      westCars += i;
    }
    long counter = 0;
    for (int i : A) {
      if (i == 0) {
        counter += westCars;
      } else {
        westCars--;
      }
    }

    if (counter > 1000000000) {
      return -1;
    }

    return (int) counter;
  }

}
