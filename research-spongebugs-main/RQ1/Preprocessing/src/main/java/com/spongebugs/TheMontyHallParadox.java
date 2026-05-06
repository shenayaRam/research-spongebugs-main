package com.sorald;
import java.util.Random;

public class TheMontyHallParadox {
   public static void main(String[] args) {
      final int NUMBER_OF_DOORS = 3;
      int winBySticking = 0;
      int winBySwitching = 0;
      int numTests = 1000000;
      Random rng = new Random();

      for (int i = 0; i < numTests; i++) {
         int selectedDoor = rng.nextInt(NUMBER_OF_DOORS);
         int trueDoor = rng.nextInt(NUMBER_OF_DOORS);
         if (selectedDoor == trueDoor) {
            ++winBySticking;
         } else {
            ++winBySwitching;
         }
      }

      System.out.println("Number of tests: " + numTests
            + "\nSticking with selected door wins:  " + winBySticking
            + " %: " + ((double) winBySticking / numTests)
            + "\nSwitching selected door wins: " + winBySwitching
            + " % " + ((double) winBySwitching / numTests));
   }
}

