package com.sorald;
public class ArrayLab {
   private int[] integerArray; // Creates arrays of integer of length inParameter.

   public ArrayLab(int inParameter) throws IllegalArgumentException {
       if (inParameter < 0) {
           throw new IllegalArgumentException("In parameter must be non-negative.");
       }
       this.integerArray = new int[inParameter];
   }
}